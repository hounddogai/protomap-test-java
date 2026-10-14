package com.acme.finance.taxops.provision.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ProvisionMetricViews {
    private ProvisionMetricViews() {}

    public static ProvisionMetricView toProvisionMetricView(ProvisionMetric item) {
        return new ProvisionMetricView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                Text.truncate(item.getName(), 120),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getFiscalPeriod(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ProvisionMetricView> toProvisionMetricViews(List<ProvisionMetric> items) {
        List<ProvisionMetricView> views = new ArrayList<>();
        for (ProvisionMetric item : items) {
            views.add(toProvisionMetricView(item));
        }
        return views;
    }

    public static double sumProvisionMetricView(ProvisionMetricView view) {
        double parsedAmount = Double.parseDouble(view.amount());
        return parsedAmount;
    }
}
