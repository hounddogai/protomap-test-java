package com.acme.finance.investor.capitalcall.forecast;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CapitalCallMetricViews {
    private CapitalCallMetricViews() {}

    public static CapitalCallMetricView toCapitalCallMetricView(CapitalCallMetric item) {
        return new CapitalCallMetricView(
                Text.truncate(item.getCode(), 64),
                item.getLabel(),
                item.getCurrency(),
                item.getCounterparty(),
                Text.truncate(item.getCountry(), 40),
                String.valueOf(item.isActive()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getVersion()),
                Text.truncate(item.getEntityCode(), 40),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CapitalCallMetricView> toCapitalCallMetricViews(List<CapitalCallMetric> items) {
        List<CapitalCallMetricView> views = new ArrayList<>();
        for (CapitalCallMetric item : items) {
            views.add(toCapitalCallMetricView(item));
        }
        return views;
    }

    public static double sumCapitalCallMetricView(CapitalCallMetricView view) {
        double parsedMinimum = Double.parseDouble(view.minimumText());
        int parsedVersion = Integer.parseInt(view.versionText());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        return parsedMinimum + (double) parsedVersion + parsedFxRate;
    }
}
