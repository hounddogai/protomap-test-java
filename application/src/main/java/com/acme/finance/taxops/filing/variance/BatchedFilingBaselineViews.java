package com.acme.finance.taxops.filing.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedFilingBaselineViews {
    private BatchedFilingBaselineViews() {}

    public static BatchedFilingBaselineView toBatchedFilingBaselineView(BatchedFilingBaseline item) {
        return new BatchedFilingBaselineView(
                Text.truncate(item.getCode(), 64),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                item.getNotes(),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getDurationMinutes()),
                item.getSegment(),
                item.getInvoiceRef(),
                item.getContactEmail(),
                Integer.toString(item.getCreatedAt()),
                Text.truncate(item.getTimezone(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedFilingBaselineView> toBatchedFilingBaselineViews(List<BatchedFilingBaseline> items) {
        List<BatchedFilingBaselineView> views = new ArrayList<>();
        for (BatchedFilingBaseline item : items) {
            views.add(toBatchedFilingBaselineView(item));
        }
        return views;
    }

    public static double sumBatchedFilingBaselineView(BatchedFilingBaselineView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return parsedInterestRate + (double) parsedExpiresAt + (double) parsedDurationMinutes;
    }
}
