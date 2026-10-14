package com.acme.finance.closeops.reconciliation.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ReconciliationEntryViews {
    private ReconciliationEntryViews() {}

    public static ReconciliationEntryView toReconciliationEntryView(ReconciliationEntry item) {
        return new ReconciliationEntryView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                String.valueOf(item.isActive()),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getPriority()),
                Integer.toString(item.getExpiresAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ReconciliationEntryView> toReconciliationEntryViews(List<ReconciliationEntry> items) {
        List<ReconciliationEntryView> views = new ArrayList<>();
        for (ReconciliationEntry item : items) {
            views.add(toReconciliationEntryView(item));
        }
        return views;
    }

    public static double sumReconciliationEntryView(ReconciliationEntryView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDateText());
        int parsedPriority = Integer.parseInt(view.priorityText());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return (double) parsedBookingDate + (double) parsedPriority + (double) parsedExpiresAt;
    }
}
