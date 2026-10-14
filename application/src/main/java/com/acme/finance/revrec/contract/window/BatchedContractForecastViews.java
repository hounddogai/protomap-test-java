package com.acme.finance.revrec.contract.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedContractForecastViews {
    private BatchedContractForecastViews() {}

    public static BatchedContractForecastView toBatchedContractForecastView(BatchedContractForecast item) {
        return new BatchedContractForecastView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                item.getGlAccount(),
                item.getLabel(),
                item.getEntityCode(),
                Integer.toString(item.getDurationMinutes()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Integer.toString(item.getBatchSize()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedContractForecastView> toBatchedContractForecastViews(List<BatchedContractForecast> items) {
        List<BatchedContractForecastView> views = new ArrayList<>();
        for (BatchedContractForecast item : items) {
            views.add(toBatchedContractForecastView(item));
        }
        return views;
    }

    public static double sumBatchedContractForecastView(BatchedContractForecastView view) {
        double parsedMinimum = Double.parseDouble(view.minimumText());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        double parsedThreshold = Double.parseDouble(view.threshold());
        return parsedMinimum + (double) parsedDurationMinutes + parsedThreshold;
    }
}
