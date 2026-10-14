package com.acme.finance.closeops.reconciliation.metric;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ReconciliationOverrideViews {
    private ReconciliationOverrideViews() {}

    public static ReconciliationOverrideView toReconciliationOverrideView(ReconciliationOverride item) {
        return new ReconciliationOverrideView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getRevision()),
                Integer.toString(item.getPriority()),
                item.getCurrency(),
                item.getSource(),
                item.getChannel(),
                item.getOwnerId(),
                item.getLocale(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ReconciliationOverrideView> toReconciliationOverrideViews(List<ReconciliationOverride> items) {
        List<ReconciliationOverrideView> views = new ArrayList<>();
        for (ReconciliationOverride item : items) {
            views.add(toReconciliationOverrideView(item));
        }
        return views;
    }

    public static double sumReconciliationOverrideView(ReconciliationOverrideView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        int parsedPriority = Integer.parseInt(view.priority());
        return (double) parsedRevision + (double) parsedPriority;
    }
}
