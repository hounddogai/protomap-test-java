package com.acme.finance.closeops.journal.batch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class JournalBatchViews {
    private JournalBatchViews() {}

    public static JournalBatchView toJournalBatchView(JournalBatch item) {
        return new JournalBatchView(
                Text.truncate(item.getCode(), 40),
                item.getTitle(),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getUpdatedAt()),
                item.getNotes(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<JournalBatchView> toJournalBatchViews(List<JournalBatch> items) {
        List<JournalBatchView> views = new ArrayList<>();
        for (JournalBatch item : items) {
            views.add(toJournalBatchView(item));
        }
        return views;
    }

    public static double sumJournalBatchView(JournalBatchView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAtText());
        double parsedScore = Double.parseDouble(view.score());
        return (double) parsedBatchSize + (double) parsedUpdatedAt + parsedScore;
    }
}
