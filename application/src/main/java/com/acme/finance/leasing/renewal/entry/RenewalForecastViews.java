package com.acme.finance.leasing.renewal.entry;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RenewalForecastViews {
    private RenewalForecastViews() {}

    public static RenewalForecastView toRenewalForecastView(RenewalForecast item) {
        return new RenewalForecastView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                Integer.toString(item.getBatchSize()),
                item.getCurrency(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                item.getTitle(),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getSequence()),
                item.getInvoiceRef(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RenewalForecastView> toRenewalForecastViews(List<RenewalForecast> items) {
        List<RenewalForecastView> views = new ArrayList<>();
        for (RenewalForecast item : items) {
            views.add(toRenewalForecastView(item));
        }
        return views;
    }

    public static double sumRenewalForecastView(RenewalForecastView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        double parsedRatio = Double.parseDouble(view.ratio());
        int parsedSequence = Integer.parseInt(view.sequence());
        return (double) parsedBatchSize + parsedRatio + (double) parsedSequence;
    }
}
