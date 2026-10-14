package com.acme.finance.credit.exposure.threshold;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ExposureRecordViews {
    private ExposureRecordViews() {}

    public static ExposureRecordView toExposureRecordView(ExposureRecord item) {
        return new ExposureRecordView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                item.getTitle(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ExposureRecordView> toExposureRecordViews(List<ExposureRecord> items) {
        List<ExposureRecordView> views = new ArrayList<>();
        for (ExposureRecord item : items) {
            views.add(toExposureRecordView(item));
        }
        return views;
    }

    public static double sumExposureRecordView(ExposureRecordView view) {
        double parsedScore = Double.parseDouble(view.score());
        double parsedMaximum = Double.parseDouble(view.maximum());
        return parsedScore + parsedMaximum;
    }
}
