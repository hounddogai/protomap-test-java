package com.acme.finance.investor.nav.batch;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualNavBudgetViews {
    private ManualNavBudgetViews() {}

    public static ManualNavBudgetView toManualNavBudgetView(ManualNavBudget item) {
        return new ManualNavBudgetView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Integer.toString(item.getUpdatedAt()),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualNavBudgetView> toManualNavBudgetViews(List<ManualNavBudget> items) {
        List<ManualNavBudgetView> views = new ArrayList<>();
        for (ManualNavBudget item : items) {
            views.add(toManualNavBudgetView(item));
        }
        return views;
    }

    public static double sumManualNavBudgetView(ManualNavBudgetView view) {
        double parsedCeiling = Double.parseDouble(view.ceiling());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAtText());
        int parsedGraceDays = Integer.parseInt(view.graceDaysText());
        return parsedCeiling + (double) parsedUpdatedAt + (double) parsedGraceDays;
    }
}
