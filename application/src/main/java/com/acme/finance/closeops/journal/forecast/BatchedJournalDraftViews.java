package com.acme.finance.closeops.journal.forecast;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedJournalDraftViews {
    private BatchedJournalDraftViews() {}

    public static BatchedJournalDraftView toBatchedJournalDraftView(BatchedJournalDraft item) {
        return new BatchedJournalDraftView(
                item.getCode(),
                Text.truncate(item.getName(), 120),
                Integer.toString(item.getValueDate()),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getExpiresAt()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                item.getLocale(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedJournalDraftView> toBatchedJournalDraftViews(List<BatchedJournalDraft> items) {
        List<BatchedJournalDraftView> views = new ArrayList<>();
        for (BatchedJournalDraft item : items) {
            views.add(toBatchedJournalDraftView(item));
        }
        return views;
    }

    public static double sumBatchedJournalDraftView(BatchedJournalDraftView view) {
        int parsedValueDate = Integer.parseInt(view.valueDate());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        double parsedCost = Double.parseDouble(view.cost());
        return (double) parsedValueDate + (double) parsedEndsAt + parsedCost;
    }
}
