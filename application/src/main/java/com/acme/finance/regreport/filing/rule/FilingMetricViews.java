package com.acme.finance.regreport.filing.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FilingMetricViews {
    private FilingMetricViews() {}

    public static FilingMetricView toFilingMetricView(FilingMetric item) {
        return new FilingMetricView(
                item.getCode(),
                item.getTitle(),
                item.getFiscalPeriod(),
                item.getCountry(),
                Integer.toString(item.getRevision()),
                Text.truncate(item.getChecksum(), 64),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                item.getGlAccount(),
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
        int parsedRevision = Integer.parseInt(view.revision());
        double parsedWeight = Double.parseDouble(view.weightText());
        return (double) parsedRevision + parsedWeight;
    }
}
