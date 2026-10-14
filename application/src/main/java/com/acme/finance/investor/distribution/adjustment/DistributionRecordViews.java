package com.acme.finance.investor.distribution.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DistributionRecordViews {
    private DistributionRecordViews() {}

    public static DistributionRecordView toDistributionRecordView(DistributionRecord item) {
        return new DistributionRecordView(
                Text.truncate(item.getCode(), 120),
                item.getName(),
                item.getCostCenter(),
                item.getInvoiceRef(),
                item.getSource(),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Integer.toString(item.getAttempts()),
                String.valueOf(item.isArchived()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DistributionRecordView> toDistributionRecordViews(List<DistributionRecord> items) {
        List<DistributionRecordView> views = new ArrayList<>();
        for (DistributionRecord item : items) {
            views.add(toDistributionRecordView(item));
        }
        return views;
    }

    public static double sumDistributionRecordView(DistributionRecordView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedDiscount = Double.parseDouble(view.discountText());
        int parsedAttempts = Integer.parseInt(view.attemptsText());
        return (double) parsedRetries + parsedDiscount + (double) parsedAttempts;
    }
}
