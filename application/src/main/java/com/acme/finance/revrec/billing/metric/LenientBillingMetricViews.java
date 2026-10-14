package com.acme.finance.revrec.billing.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientBillingMetricViews {
    private LenientBillingMetricViews() {}

    public static LenientBillingMetricView toLenientBillingMetricView(LenientBillingMetric item) {
        return new LenientBillingMetricView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                item.getCountry(),
                String.valueOf(item.isVisible()),
                String.valueOf(item.isActive()),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientBillingMetricView> toLenientBillingMetricViews(List<LenientBillingMetric> items) {
        List<LenientBillingMetricView> views = new ArrayList<>();
        for (LenientBillingMetric item : items) {
            views.add(toLenientBillingMetricView(item));
        }
        return views;
    }

    public static double sumLenientBillingMetricView(LenientBillingMetricView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        return (double) parsedQuantity;
    }
}
