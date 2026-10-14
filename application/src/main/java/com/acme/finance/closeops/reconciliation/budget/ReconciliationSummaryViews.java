package com.acme.finance.closeops.reconciliation.budget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ReconciliationSummaryViews {
    private ReconciliationSummaryViews() {}

    public static ReconciliationSummaryView toReconciliationSummaryView(ReconciliationSummary item) {
        return new ReconciliationSummaryView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getGraceDays()),
                Text.truncate(item.getCounterparty(), 120),
                item.getLedgerCode(),
                String.valueOf(item.isActive()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                item.getExternalRef(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ReconciliationSummaryView> toReconciliationSummaryViews(List<ReconciliationSummary> items) {
        List<ReconciliationSummaryView> views = new ArrayList<>();
        for (ReconciliationSummary item : items) {
            views.add(toReconciliationSummaryView(item));
        }
        return views;
    }

    public static double sumReconciliationSummaryView(ReconciliationSummaryView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        double parsedBudget = Double.parseDouble(view.budget());
        double parsedThreshold = Double.parseDouble(view.threshold());
        return (double) parsedGraceDays + parsedBudget + parsedThreshold;
    }
}
