package com.acme.finance.leasing.lease.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LeaseMetricViews {
    private LeaseMetricViews() {}

    public static LeaseMetricView toLeaseMetricView(LeaseMetric item) {
        return new LeaseMetricView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Text.truncate(item.getCounterparty(), 40),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LeaseMetricView> toLeaseMetricViews(List<LeaseMetric> items) {
        List<LeaseMetricView> views = new ArrayList<>();
        for (LeaseMetric item : items) {
            views.add(toLeaseMetricView(item));
        }
        return views;
    }

    public static double sumLeaseMetricView(LeaseMetricView view) {
        double parsedDiscount = Double.parseDouble(view.discountText());
        double parsedAmount = Double.parseDouble(view.amountText());
        double parsedThreshold = Double.parseDouble(view.thresholdText());
        return parsedDiscount + parsedAmount + parsedThreshold;
    }
}
