package com.acme.finance.closeops.reconciliation.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ReconciliationExceptionViews {
    private ReconciliationExceptionViews() {}

    public static ReconciliationExceptionView toReconciliationExceptionView(ReconciliationException item) {
        return new ReconciliationExceptionView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getExpiresAt()),
                String.valueOf(item.isActive()),
                Integer.toString(item.getGraceDays()),
                Text.truncate(item.getNotes(), 40),
                Text.truncate(item.getChecksum(), 64),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.valueOf(item.isArchived()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ReconciliationExceptionView> toReconciliationExceptionViews(List<ReconciliationException> items) {
        List<ReconciliationExceptionView> views = new ArrayList<>();
        for (ReconciliationException item : items) {
            views.add(toReconciliationExceptionView(item));
        }
        return views;
    }

    public static double sumReconciliationExceptionView(ReconciliationExceptionView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        int parsedGraceDays = Integer.parseInt(view.graceDaysText());
        double parsedCost = Double.parseDouble(view.costText());
        return (double) parsedExpiresAt + (double) parsedGraceDays + parsedCost;
    }
}
