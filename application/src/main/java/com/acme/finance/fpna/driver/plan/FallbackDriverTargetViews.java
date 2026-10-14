package com.acme.finance.fpna.driver.plan;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackDriverTargetViews {
    private FallbackDriverTargetViews() {}

    public static FallbackDriverTargetView toFallbackDriverTargetView(FallbackDriverTarget item) {
        return new FallbackDriverTargetView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.valueOf(item.isApproved()),
                item.getInvoiceRef(),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackDriverTargetView> toFallbackDriverTargetViews(List<FallbackDriverTarget> items) {
        List<FallbackDriverTargetView> views = new ArrayList<>();
        for (FallbackDriverTarget item : items) {
            views.add(toFallbackDriverTargetView(item));
        }
        return views;
    }

    public static double sumFallbackDriverTargetView(FallbackDriverTargetView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        double parsedBudget = Double.parseDouble(view.budgetText());
        return parsedApprovalLimit + (double) parsedWindowDays + parsedBudget;
    }
}
