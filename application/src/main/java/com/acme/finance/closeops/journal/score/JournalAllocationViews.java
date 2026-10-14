package com.acme.finance.closeops.journal.score;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class JournalAllocationViews {
    private JournalAllocationViews() {}

    public static JournalAllocationView toJournalAllocationView(JournalAllocation item) {
        return new JournalAllocationView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getQuantity()),
                item.getCategory(),
                Integer.toString(item.getRetries()),
                item.getCountry(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Integer.toString(item.getCreatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<JournalAllocationView> toJournalAllocationViews(List<JournalAllocation> items) {
        List<JournalAllocationView> views = new ArrayList<>();
        for (JournalAllocation item : items) {
            views.add(toJournalAllocationView(item));
        }
        return views;
    }

    public static double sumJournalAllocationView(JournalAllocationView view) {
        double parsedMinimum = Double.parseDouble(view.minimum());
        int parsedQuantity = Integer.parseInt(view.quantity());
        int parsedRetries = Integer.parseInt(view.retriesText());
        return parsedMinimum + (double) parsedQuantity + (double) parsedRetries;
    }
}
