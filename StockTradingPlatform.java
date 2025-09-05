import java.util.*;

class Stock {
    String symbol;
    double price;

    Stock(String symbol, double price) {
        this.symbol = symbol;
        this.price = price;
    }

    void updatePrice() {
        // Random price fluctuation
        double change = (Math.random() - 0.5) * 10;
        price += change;
        if (price < 1) price = 1; // prevent negative
    }
}

class Portfolio {
    Map<String, Integer> holdings = new HashMap<>();
    double cash = 100000;

    void buy(Stock stock, int qty) {
        double cost = stock.price * qty;
        if (cash >= cost) {
            cash -= cost;
            holdings.put(stock.symbol, holdings.getOrDefault(stock.symbol, 0) + qty);
            System.out.println("✅ Bought " + qty + " shares of " + stock.symbol + " @ " + stock.price);
        } else {
            System.out.println("❌ Not enough cash!");
        }
    }

    void sell(Stock stock, int qty) {
        int owned = holdings.getOrDefault(stock.symbol, 0);
        if (owned >= qty) {
            cash += stock.price * qty;
            holdings.put(stock.symbol, owned - qty);
            System.out.println("✅ Sold " + qty + " shares of " + stock.symbol + " @ " + stock.price);
        } else {
            System.out.println("❌ Not enough shares!");
        }
    }

    void display() {
        System.out.println("\n📊 Portfolio:");
        for (String s : holdings.keySet()) {
            System.out.println(s + " → " + holdings.get(s) + " shares");
        }
        System.out.println("Cash: ₹" + cash);
    }
}

public class StockTradingPlatform {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<Stock> stocks = new ArrayList<>();
        stocks.add(new Stock("TCS", 3450));
        stocks.add(new Stock("INFY", 1520));
        stocks.add(new Stock("RELIANCE", 2510));
        stocks.add(new Stock("HDFC", 2895));

        Portfolio portfolio = new Portfolio();

        while (true) {
            System.out.println("\n===== Market =====");
            for (Stock s : stocks) {
                s.updatePrice();
                System.out.println(s.symbol + " → ₹" + String.format("%.2f", s.price));
            }

            System.out.println("\n1. Buy\n2. Sell\n3. Portfolio\n4. Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();

            if (choice == 1 || choice == 2) {
                System.out.print("Enter Stock Symbol: ");
                String symbol = sc.next().toUpperCase();
                Stock sel = null;
                for (Stock s : stocks) {
                    if (s.symbol.equals(symbol)) {
                        sel = s;
                        break;
                    }
                }
                if (sel == null) {
                    System.out.println("❌ Stock not found!");
                    continue;
                }
                System.out.print("Enter quantity: ");
                int qty = sc.nextInt();
                if (choice == 1) portfolio.buy(sel, qty);
                else portfolio.sell(sel, qty);
            } else if (choice == 3) {
                portfolio.display();
            } else if (choice == 4) {
                break;
            }
        }
        sc.close();
    }
}
