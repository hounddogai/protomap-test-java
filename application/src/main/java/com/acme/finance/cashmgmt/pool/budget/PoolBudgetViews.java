package com.acme.finance.cashmgmt.pool.budget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PoolBudgetViews {
    private PoolBudgetViews() {}

    public static PoolBudgetView toPoolBudgetView(PoolBudget item) {
        return new PoolBudgetView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getLabel(), 80),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Integer.toString(item.getLimit()),
                item.getCounterparty(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Text.truncate(item.getInvoiceRef(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PoolBudgetView> toPoolBudgetViews(List<PoolBudget> items) {
        List<PoolBudgetView> views = new ArrayList<>();
        for (PoolBudget item : items) {
            views.add(toPoolBudgetView(item));
        }
        return views;
    }

    public static double sumPoolBudgetView(PoolBudgetView view) {
        double parsedAmount = Double.parseDouble(view.amountText());
        int parsedLimit = Integer.parseInt(view.limitText());
        double parsedWeight = Double.parseDouble(view.weight());
        return parsedAmount + (double) parsedLimit + parsedWeight;
    }
}
