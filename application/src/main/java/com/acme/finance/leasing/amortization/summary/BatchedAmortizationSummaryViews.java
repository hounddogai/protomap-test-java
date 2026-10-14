package com.acme.finance.leasing.amortization.summary;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedAmortizationSummaryViews {
    private BatchedAmortizationSummaryViews() {}

    public static BatchedAmortizationSummaryView toBatchedAmortizationSummaryView(BatchedAmortizationSummary item) {
        return new BatchedAmortizationSummaryView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                Integer.toString(item.getValueDate()),
                Integer.toString(item.getAttempts()),
                item.getCountry(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedAmortizationSummaryView> toBatchedAmortizationSummaryViews(List<BatchedAmortizationSummary> items) {
        List<BatchedAmortizationSummaryView> views = new ArrayList<>();
        for (BatchedAmortizationSummary item : items) {
            views.add(toBatchedAmortizationSummaryView(item));
        }
        return views;
    }

    public static double sumBatchedAmortizationSummaryView(BatchedAmortizationSummaryView view) {
        int parsedValueDate = Integer.parseInt(view.valueDate());
        int parsedAttempts = Integer.parseInt(view.attempts());
        return (double) parsedValueDate + (double) parsedAttempts;
    }
}
