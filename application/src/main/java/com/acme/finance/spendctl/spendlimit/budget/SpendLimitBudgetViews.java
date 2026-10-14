package com.acme.finance.spendctl.spendlimit.budget;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SpendLimitBudgetViews {
    private SpendLimitBudgetViews() {}

    public static SpendLimitBudgetView toSpendLimitBudgetView(SpendLimitBudget item) {
        return new SpendLimitBudgetView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SpendLimitBudgetView> toSpendLimitBudgetViews(List<SpendLimitBudget> items) {
        List<SpendLimitBudgetView> views = new ArrayList<>();
        for (SpendLimitBudget item : items) {
            views.add(toSpendLimitBudgetView(item));
        }
        return views;
    }

    public static double sumSpendLimitBudgetView(SpendLimitBudgetView view) {
        double parsedFxRate = Double.parseDouble(view.fxRateText());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        int parsedQuantity = Integer.parseInt(view.quantity());
        return parsedFxRate + (double) parsedBatchSize + (double) parsedQuantity;
    }
}
