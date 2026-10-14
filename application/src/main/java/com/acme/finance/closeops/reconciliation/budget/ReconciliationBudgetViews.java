package com.acme.finance.closeops.reconciliation.budget;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ReconciliationBudgetViews {
    private ReconciliationBudgetViews() {}

    public static ReconciliationBudgetView toReconciliationBudgetView(ReconciliationBudget item) {
        return new ReconciliationBudgetView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getEndsAt()),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getRevision()),
                String.valueOf(item.isArchived()),
                item.getOwnerId(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ReconciliationBudgetView> toReconciliationBudgetViews(List<ReconciliationBudget> items) {
        List<ReconciliationBudgetView> views = new ArrayList<>();
        for (ReconciliationBudget item : items) {
            views.add(toReconciliationBudgetView(item));
        }
        return views;
    }

    public static double sumReconciliationBudgetView(ReconciliationBudgetView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAtText());
        int parsedBookingDate = Integer.parseInt(view.bookingDateText());
        int parsedRevision = Integer.parseInt(view.revision());
        return (double) parsedEndsAt + (double) parsedBookingDate + (double) parsedRevision;
    }
}
