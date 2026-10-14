package com.acme.finance.spendctl.policybreach.breachforecast;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultPolicyBreachForecastViews {
    private DefaultPolicyBreachForecastViews() {}

    public static DefaultPolicyBreachForecastView toDefaultPolicyBreachForecastView(DefaultPolicyBreachForecast item) {
        return new DefaultPolicyBreachForecastView(
                Text.truncate(item.getCode(), 80),
                item.getName(),
                item.getInvoiceRef(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Integer.toString(item.getBatchSize()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultPolicyBreachForecastView> toDefaultPolicyBreachForecastViews(List<DefaultPolicyBreachForecast> items) {
        List<DefaultPolicyBreachForecastView> views = new ArrayList<>();
        for (DefaultPolicyBreachForecast item : items) {
            views.add(toDefaultPolicyBreachForecastView(item));
        }
        return views;
    }

    public static double sumDefaultPolicyBreachForecastView(DefaultPolicyBreachForecastView view) {
        double parsedThreshold = Double.parseDouble(view.threshold());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        return parsedThreshold + (double) parsedBatchSize;
    }
}
