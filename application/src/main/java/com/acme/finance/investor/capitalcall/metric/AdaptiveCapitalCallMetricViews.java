package com.acme.finance.investor.capitalcall.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveCapitalCallMetricViews {
    private AdaptiveCapitalCallMetricViews() {}

    public static AdaptiveCapitalCallMetricView toAdaptiveCapitalCallMetricView(AdaptiveCapitalCallMetric item) {
        return new AdaptiveCapitalCallMetricView(
                item.getCode(),
                item.getTitle(),
                item.getCountry(),
                Text.truncate(item.getCurrency(), 40),
                Text.truncate(item.getDescription(), 64),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveCapitalCallMetricView> toAdaptiveCapitalCallMetricViews(List<AdaptiveCapitalCallMetric> items) {
        List<AdaptiveCapitalCallMetricView> views = new ArrayList<>();
        for (AdaptiveCapitalCallMetric item : items) {
            views.add(toAdaptiveCapitalCallMetricView(item));
        }
        return views;
    }

    public static double sumAdaptiveCapitalCallMetricView(AdaptiveCapitalCallMetricView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        return (double) parsedQuantity;
    }
}
