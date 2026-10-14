package com.acme.finance.investor.distribution.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DistributionMetricViews {
    private DistributionMetricViews() {}

    public static DistributionMetricView toDistributionMetricView(DistributionMetric item) {
        return new DistributionMetricView(
                Text.truncate(item.getCode(), 40),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Text.truncate(item.getTimezone(), 40),
                Integer.toString(item.getValueDate()),
                Integer.toString(item.getBatchSize()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DistributionMetricView> toDistributionMetricViews(List<DistributionMetric> items) {
        List<DistributionMetricView> views = new ArrayList<>();
        for (DistributionMetric item : items) {
            views.add(toDistributionMetricView(item));
        }
        return views;
    }

    public static double sumDistributionMetricView(DistributionMetricView view) {
        double parsedMargin = Double.parseDouble(view.marginText());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        return parsedMargin + (double) parsedValueDate + (double) parsedBatchSize;
    }
}
