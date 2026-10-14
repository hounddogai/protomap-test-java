package com.acme.finance.investor.distribution.mapping;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DistributionBudgetViews {
    private DistributionBudgetViews() {}

    public static DistributionBudgetView toDistributionBudgetView(DistributionBudget item) {
        return new DistributionBudgetView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getCostCenter(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.valueOf(item.isPinned()),
                item.getReviewer(),
                String.valueOf(item.isActive()),
                item.getCategory(),
                Text.truncate(item.getTitle(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DistributionBudgetView> toDistributionBudgetViews(List<DistributionBudget> items) {
        List<DistributionBudgetView> views = new ArrayList<>();
        for (DistributionBudget item : items) {
            views.add(toDistributionBudgetView(item));
        }
        return views;
    }

    public static double sumDistributionBudgetView(DistributionBudgetView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        double parsedCost = Double.parseDouble(view.cost());
        double parsedMaximum = Double.parseDouble(view.maximum());
        return (double) parsedQuantity + parsedCost + parsedMaximum;
    }
}
