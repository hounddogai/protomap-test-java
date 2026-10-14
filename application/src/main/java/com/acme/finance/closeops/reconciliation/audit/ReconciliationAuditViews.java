package com.acme.finance.closeops.reconciliation.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ReconciliationAuditViews {
    private ReconciliationAuditViews() {}

    public static ReconciliationAuditView toReconciliationAuditView(ReconciliationAudit item) {
        return new ReconciliationAuditView(
                Text.truncate(item.getCode(), 40),
                item.getTitle(),
                item.getLedgerCode(),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Integer.toString(item.getStartsAt()),
                Text.truncate(item.getOwnerId(), 80),
                Integer.toString(item.getBatchSize()),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ReconciliationAuditView> toReconciliationAuditViews(List<ReconciliationAudit> items) {
        List<ReconciliationAuditView> views = new ArrayList<>();
        for (ReconciliationAudit item : items) {
            views.add(toReconciliationAuditView(item));
        }
        return views;
    }

    public static double sumReconciliationAuditView(ReconciliationAuditView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        double parsedThreshold = Double.parseDouble(view.threshold());
        double parsedFxRate = Double.parseDouble(view.fxRateText());
        return (double) parsedQuantity + parsedThreshold + parsedFxRate;
    }
}
