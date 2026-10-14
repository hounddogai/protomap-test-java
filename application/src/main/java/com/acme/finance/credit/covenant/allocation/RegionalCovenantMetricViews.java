package com.acme.finance.credit.covenant.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalCovenantMetricViews {
    private RegionalCovenantMetricViews() {}

    public static RegionalCovenantMetricView toRegionalCovenantMetricView(RegionalCovenantMetric item) {
        return new RegionalCovenantMetricView(
                Text.truncate(item.getCode(), 80),
                item.getTitle(),
                item.getEntityCode(),
                item.getContactEmail(),
                Integer.toString(item.getGraceDays()),
                Integer.toString(item.getValueDate()),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getCreatedAt()),
                Integer.toString(item.getDurationMinutes()),
                Integer.toString(item.getEndsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalCovenantMetricView> toRegionalCovenantMetricViews(List<RegionalCovenantMetric> items) {
        List<RegionalCovenantMetricView> views = new ArrayList<>();
        for (RegionalCovenantMetric item : items) {
            views.add(toRegionalCovenantMetricView(item));
        }
        return views;
    }

    public static double sumRegionalCovenantMetricView(RegionalCovenantMetricView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        return (double) parsedGraceDays + (double) parsedValueDate + (double) parsedBatchSize;
    }
}
