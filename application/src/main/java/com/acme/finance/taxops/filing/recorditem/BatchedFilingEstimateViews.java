package com.acme.finance.taxops.filing.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedFilingEstimateViews {
    private BatchedFilingEstimateViews() {}

    public static BatchedFilingEstimateView toBatchedFilingEstimateView(BatchedFilingEstimate item) {
        return new BatchedFilingEstimateView(
                item.getCode(),
                item.getTitle(),
                Text.truncate(item.getLocale(), 40),
                item.getChannel(),
                item.getLabel(),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedFilingEstimateView> toBatchedFilingEstimateViews(List<BatchedFilingEstimate> items) {
        List<BatchedFilingEstimateView> views = new ArrayList<>();
        for (BatchedFilingEstimate item : items) {
            views.add(toBatchedFilingEstimateView(item));
        }
        return views;
    }

    public static double sumBatchedFilingEstimateView(BatchedFilingEstimateView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        return (double) parsedQuantity;
    }
}
