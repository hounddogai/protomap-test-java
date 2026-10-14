package com.acme.finance.leasing.lease.agreement;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalLeaseBudgetViews {
    private GlobalLeaseBudgetViews() {}

    public static GlobalLeaseBudgetView toGlobalLeaseBudgetView(GlobalLeaseBudget item) {
        return new GlobalLeaseBudgetView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                item.getCounterparty(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalLeaseBudgetView> toGlobalLeaseBudgetViews(List<GlobalLeaseBudget> items) {
        List<GlobalLeaseBudgetView> views = new ArrayList<>();
        for (GlobalLeaseBudget item : items) {
            views.add(toGlobalLeaseBudgetView(item));
        }
        return views;
    }

    public static double sumGlobalLeaseBudgetView(GlobalLeaseBudgetView view) {
        double parsedBudget = Double.parseDouble(view.budget());
        int parsedWindowDays = Integer.parseInt(view.windowDaysText());
        double parsedMinimum = Double.parseDouble(view.minimum());
        return parsedBudget + (double) parsedWindowDays + parsedMinimum;
    }
}
