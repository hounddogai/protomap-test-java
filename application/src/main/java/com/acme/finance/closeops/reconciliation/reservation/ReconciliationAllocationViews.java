package com.acme.finance.closeops.reconciliation.reservation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ReconciliationAllocationViews {
    private ReconciliationAllocationViews() {}

    public static ReconciliationAllocationView toReconciliationAllocationView(ReconciliationAllocation item) {
        return new ReconciliationAllocationView(
                item.getCode(),
                Text.truncate(item.getName(), 80),
                Integer.toString(item.getPriority()),
                item.getNotes(),
                Integer.toString(item.getAttempts()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ReconciliationAllocationView> toReconciliationAllocationViews(List<ReconciliationAllocation> items) {
        List<ReconciliationAllocationView> views = new ArrayList<>();
        for (ReconciliationAllocation item : items) {
            views.add(toReconciliationAllocationView(item));
        }
        return views;
    }

    public static double sumReconciliationAllocationView(ReconciliationAllocationView view) {
        int parsedPriority = Integer.parseInt(view.priority());
        int parsedAttempts = Integer.parseInt(view.attempts());
        return (double) parsedPriority + (double) parsedAttempts;
    }
}
