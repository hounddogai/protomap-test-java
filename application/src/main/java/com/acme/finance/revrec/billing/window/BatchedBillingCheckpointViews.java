package com.acme.finance.revrec.billing.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedBillingCheckpointViews {
    private BatchedBillingCheckpointViews() {}

    public static BatchedBillingCheckpointView toBatchedBillingCheckpointView(BatchedBillingCheckpoint item) {
        return new BatchedBillingCheckpointView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getAttempts()),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getLocale(),
                Text.truncate(item.getContactEmail(), 80),
                item.getNotes(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedBillingCheckpointView> toBatchedBillingCheckpointViews(List<BatchedBillingCheckpoint> items) {
        List<BatchedBillingCheckpointView> views = new ArrayList<>();
        for (BatchedBillingCheckpoint item : items) {
            views.add(toBatchedBillingCheckpointView(item));
        }
        return views;
    }

    public static double sumBatchedBillingCheckpointView(BatchedBillingCheckpointView view) {
        int parsedAttempts = Integer.parseInt(view.attempts());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        double parsedScore = Double.parseDouble(view.scoreText());
        return (double) parsedAttempts + (double) parsedBatchSize + parsedScore;
    }
}
