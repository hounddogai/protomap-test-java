package com.acme.finance.credit.exposure.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ExposureMetricViews {
    private ExposureMetricViews() {}

    public static ExposureMetricView toExposureMetricView(ExposureMetric item) {
        return new ExposureMetricView(
                item.getCode(),
                Text.truncate(item.getTitle(), 64),
                item.getPhone(),
                item.getCostCenter(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ExposureMetricView> toExposureMetricViews(List<ExposureMetric> items) {
        List<ExposureMetricView> views = new ArrayList<>();
        for (ExposureMetric item : items) {
            views.add(toExposureMetricView(item));
        }
        return views;
    }

    public static double sumExposureMetricView(ExposureMetricView view) {
        double parsedExposure = Double.parseDouble(view.exposure());
        return parsedExposure;
    }
}
