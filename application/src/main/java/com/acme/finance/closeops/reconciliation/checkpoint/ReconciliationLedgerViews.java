package com.acme.finance.closeops.reconciliation.checkpoint;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ReconciliationLedgerViews {
    private ReconciliationLedgerViews() {}

    public static ReconciliationLedgerView toReconciliationLedgerView(ReconciliationLedger item) {
        return new ReconciliationLedgerView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                item.getLocale(),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.valueOf(item.isArchived()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ReconciliationLedgerView> toReconciliationLedgerViews(List<ReconciliationLedger> items) {
        List<ReconciliationLedgerView> views = new ArrayList<>();
        for (ReconciliationLedger item : items) {
            views.add(toReconciliationLedgerView(item));
        }
        return views;
    }

    public static double sumReconciliationLedgerView(ReconciliationLedgerView view) {
        double parsedPrincipal = Double.parseDouble(view.principal());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        return parsedPrincipal + parsedTaxRate + (double) parsedWindowDays;
    }
}
