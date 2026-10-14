package com.acme.finance.taxops.filing.request;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FilingMetricViews {
    private FilingMetricViews() {}

    public static FilingMetricView toFilingMetricView(FilingMetric item) {
        return new FilingMetricView(
                Text.truncate(item.getCode(), 40),
                Text.truncate(item.getName(), 80),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Integer.toString(item.getGraceDays()),
                item.getExternalRef(),
                String.valueOf(item.isVisible()),
                item.getFiscalPeriod(),
                item.getGlAccount(),
                Integer.toString(item.getCapacity()),
                item.getInvoiceRef(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FilingMetricView> toFilingMetricViews(List<FilingMetric> items) {
        List<FilingMetricView> views = new ArrayList<>();
        for (FilingMetric item : items) {
            views.add(toFilingMetricView(item));
        }
        return views;
    }

    public static double sumFilingMetricView(FilingMetricView view) {
        double parsedWeight = Double.parseDouble(view.weight());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        int parsedCapacity = Integer.parseInt(view.capacityText());
        return parsedWeight + (double) parsedGraceDays + (double) parsedCapacity;
    }
}
