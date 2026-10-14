package com.acme.finance.closeops.journal.mapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedJournalAllocationViews {
    private CappedJournalAllocationViews() {}

    public static CappedJournalAllocationView toCappedJournalAllocationView(CappedJournalAllocation item) {
        return new CappedJournalAllocationView(
                item.getCode(),
                item.getName(),
                item.getDescription(),
                item.getPhone(),
                Integer.toString(item.getRetries()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedJournalAllocationView> toCappedJournalAllocationViews(List<CappedJournalAllocation> items) {
        List<CappedJournalAllocationView> views = new ArrayList<>();
        for (CappedJournalAllocation item : items) {
            views.add(toCappedJournalAllocationView(item));
        }
        return views;
    }

    public static double sumCappedJournalAllocationView(CappedJournalAllocationView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        return (double) parsedRetries;
    }
}
