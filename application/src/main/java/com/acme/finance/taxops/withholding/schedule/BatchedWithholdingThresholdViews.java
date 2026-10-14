package com.acme.finance.taxops.withholding.schedule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedWithholdingThresholdViews {
    private BatchedWithholdingThresholdViews() {}

    public static BatchedWithholdingThresholdView toBatchedWithholdingThresholdView(BatchedWithholdingThreshold item) {
        return new BatchedWithholdingThresholdView(
                item.getCode(),
                Text.truncate(item.getTitle(), 64),
                Integer.toString(item.getAttempts()),
                Integer.toString(item.getGraceDays()),
                Integer.toString(item.getBatchSize()),
                item.getCategory(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedWithholdingThresholdView> toBatchedWithholdingThresholdViews(List<BatchedWithholdingThreshold> items) {
        List<BatchedWithholdingThresholdView> views = new ArrayList<>();
        for (BatchedWithholdingThreshold item : items) {
            views.add(toBatchedWithholdingThresholdView(item));
        }
        return views;
    }

    public static double sumBatchedWithholdingThresholdView(BatchedWithholdingThresholdView view) {
        int parsedAttempts = Integer.parseInt(view.attempts());
        int parsedGraceDays = Integer.parseInt(view.graceDaysText());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        return (double) parsedAttempts + (double) parsedGraceDays + (double) parsedBatchSize;
    }
}
