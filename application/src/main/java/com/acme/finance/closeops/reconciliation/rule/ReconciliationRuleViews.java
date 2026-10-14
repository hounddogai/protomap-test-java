package com.acme.finance.closeops.reconciliation.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ReconciliationRuleViews {
    private ReconciliationRuleViews() {}

    public static ReconciliationRuleView toReconciliationRuleView(ReconciliationRule item) {
        return new ReconciliationRuleView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getGraceDays()),
                Text.truncate(item.getSegment(), 120),
                item.getRegion(),
                Integer.toString(item.getDurationMinutes()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ReconciliationRuleView> toReconciliationRuleViews(List<ReconciliationRule> items) {
        List<ReconciliationRuleView> views = new ArrayList<>();
        for (ReconciliationRule item : items) {
            views.add(toReconciliationRuleView(item));
        }
        return views;
    }

    public static double sumReconciliationRuleView(ReconciliationRuleView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        double parsedCost = Double.parseDouble(view.costText());
        return (double) parsedGraceDays + (double) parsedDurationMinutes + parsedCost;
    }
}
