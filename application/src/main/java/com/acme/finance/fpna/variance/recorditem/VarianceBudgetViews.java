package com.acme.finance.fpna.variance.recorditem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class VarianceBudgetViews {
    private VarianceBudgetViews() {}

    public static VarianceBudgetView toVarianceBudgetView(VarianceBudget item) {
        return new VarianceBudgetView(
                item.getCode(),
                item.getName(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                item.getPhone(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<VarianceBudgetView> toVarianceBudgetViews(List<VarianceBudget> items) {
        List<VarianceBudgetView> views = new ArrayList<>();
        for (VarianceBudget item : items) {
            views.add(toVarianceBudgetView(item));
        }
        return views;
    }

    public static double sumVarianceBudgetView(VarianceBudgetView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimitText());
        double parsedThreshold = Double.parseDouble(view.threshold());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        return parsedApprovalLimit + parsedThreshold + (double) parsedGraceDays;
    }
}
