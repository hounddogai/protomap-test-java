package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledReconciliationAuditViews {
    private ScheduledReconciliationAuditViews() {}

    public static ScheduledReconciliationAuditView toScheduledReconciliationAuditView(ScheduledReconciliationAudit item) {
        return new ScheduledReconciliationAuditView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getName(), 40),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                item.getTimezone(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledReconciliationAuditView> toScheduledReconciliationAuditViews(List<ScheduledReconciliationAudit> items) {
        List<ScheduledReconciliationAuditView> views = new ArrayList<>();
        for (ScheduledReconciliationAudit item : items) {
            views.add(toScheduledReconciliationAuditView(item));
        }
        return views;
    }

    public static double sumScheduledReconciliationAuditView(ScheduledReconciliationAuditView view) {
        double parsedWeight = Double.parseDouble(view.weight());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return parsedWeight + parsedFloorValue + parsedInterestRate;
    }
}
