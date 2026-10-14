package com.acme.finance.taxops.filing.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalFilingForecastViews {
    private GlobalFilingForecastViews() {}

    public static GlobalFilingForecastView toGlobalFilingForecastView(GlobalFilingForecast item) {
        return new GlobalFilingForecastView(
                Text.truncate(item.getCode(), 40),
                item.getTitle(),
                Text.truncate(item.getContactEmail(), 80),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                item.getChecksum(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Integer.toString(item.getEndsAt()),
                Integer.toString(item.getStartsAt()),
                item.getOwnerId(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalFilingForecastView> toGlobalFilingForecastViews(List<GlobalFilingForecast> items) {
        List<GlobalFilingForecastView> views = new ArrayList<>();
        for (GlobalFilingForecast item : items) {
            views.add(toGlobalFilingForecastView(item));
        }
        return views;
    }

    public static double sumGlobalFilingForecastView(GlobalFilingForecastView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        double parsedThreshold = Double.parseDouble(view.threshold());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        return parsedTaxRate + parsedThreshold + (double) parsedEndsAt;
    }
}
