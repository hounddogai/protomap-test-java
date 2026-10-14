package com.acme.finance.closeops.consolidation.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedConsolidationTargetViews {
    private BatchedConsolidationTargetViews() {}

    public static BatchedConsolidationTargetView toBatchedConsolidationTargetView(BatchedConsolidationTarget item) {
        return new BatchedConsolidationTargetView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedConsolidationTargetView> toBatchedConsolidationTargetViews(List<BatchedConsolidationTarget> items) {
        List<BatchedConsolidationTargetView> views = new ArrayList<>();
        for (BatchedConsolidationTarget item : items) {
            views.add(toBatchedConsolidationTargetView(item));
        }
        return views;
    }

    public static double sumBatchedConsolidationTargetView(BatchedConsolidationTargetView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAtText());
        int parsedGraceDays = Integer.parseInt(view.graceDaysText());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return (double) parsedExpiresAt + (double) parsedGraceDays + parsedTaxRate;
    }
}
