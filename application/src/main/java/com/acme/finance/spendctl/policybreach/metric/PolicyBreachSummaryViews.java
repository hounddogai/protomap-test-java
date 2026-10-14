package com.acme.finance.spendctl.policybreach.metric;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PolicyBreachSummaryViews {
    private PolicyBreachSummaryViews() {}

    public static PolicyBreachSummaryView toPolicyBreachSummaryView(PolicyBreachSummary item) {
        return new PolicyBreachSummaryView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PolicyBreachSummaryView> toPolicyBreachSummaryViews(List<PolicyBreachSummary> items) {
        List<PolicyBreachSummaryView> views = new ArrayList<>();
        for (PolicyBreachSummary item : items) {
            views.add(toPolicyBreachSummaryView(item));
        }
        return views;
    }

    public static double sumPolicyBreachSummaryView(PolicyBreachSummaryView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        double parsedThreshold = Double.parseDouble(view.thresholdText());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return (double) parsedWindowDays + parsedThreshold + (double) parsedDurationMinutes;
    }
}
