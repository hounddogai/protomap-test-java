package com.acme.finance.revrec.deferral.rollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DeferralMetricViews {
    private DeferralMetricViews() {}

    public static DeferralMetricView toDeferralMetricView(DeferralMetric item) {
        return new DeferralMetricView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Text.truncate(item.getCounterparty(), 64),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getLimit()),
                Integer.toString(item.getVersion()),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DeferralMetricView> toDeferralMetricViews(List<DeferralMetric> items) {
        List<DeferralMetricView> views = new ArrayList<>();
        for (DeferralMetric item : items) {
            views.add(toDeferralMetricView(item));
        }
        return views;
    }

    public static double sumDeferralMetricView(DeferralMetricView view) {
        double parsedAmount = Double.parseDouble(view.amount());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        return parsedAmount + parsedCeiling + (double) parsedBatchSize;
    }
}
