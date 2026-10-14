package com.acme.finance.leasing.renewal.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RenewalBatchViews {
    private RenewalBatchViews() {}

    public static RenewalBatchView toRenewalBatchView(RenewalBatch item) {
        return new RenewalBatchView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getCreatedAt()),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                item.getRegion(),
                Text.truncate(item.getSource(), 120),
                Integer.toString(item.getSequence()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RenewalBatchView> toRenewalBatchViews(List<RenewalBatch> items) {
        List<RenewalBatchView> views = new ArrayList<>();
        for (RenewalBatch item : items) {
            views.add(toRenewalBatchView(item));
        }
        return views;
    }

    public static double sumRenewalBatchView(RenewalBatchView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedTaxRate = Double.parseDouble(view.taxRateText());
        return (double) parsedCreatedAt + (double) parsedRetries + parsedTaxRate;
    }
}
