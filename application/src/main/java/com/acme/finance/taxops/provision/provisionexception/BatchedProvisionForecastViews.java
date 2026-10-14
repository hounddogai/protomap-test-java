package com.acme.finance.taxops.provision.provisionexception;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedProvisionForecastViews {
    private BatchedProvisionForecastViews() {}

    public static BatchedProvisionForecastView toBatchedProvisionForecastView(BatchedProvisionForecast item) {
        return new BatchedProvisionForecastView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Integer.toString(item.getValueDate()),
                item.getTitle(),
                Integer.toString(item.getCreatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedProvisionForecastView> toBatchedProvisionForecastViews(List<BatchedProvisionForecast> items) {
        List<BatchedProvisionForecastView> views = new ArrayList<>();
        for (BatchedProvisionForecast item : items) {
            views.add(toBatchedProvisionForecastView(item));
        }
        return views;
    }

    public static double sumBatchedProvisionForecastView(BatchedProvisionForecastView view) {
        double parsedMargin = Double.parseDouble(view.marginText());
        double parsedMaximum = Double.parseDouble(view.maximumText());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        return parsedMargin + parsedMaximum + (double) parsedValueDate;
    }
}
