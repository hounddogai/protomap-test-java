package com.acme.finance.cashmgmt.forecast.summary;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ForecastBatchViews {
    private ForecastBatchViews() {}

    public static ForecastBatchView toForecastBatchView(ForecastBatch item) {
        return new ForecastBatchView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getRevision()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getSequence()),
                item.getPhone(),
                Integer.toString(item.getValueDate()),
                Integer.toString(item.getStartsAt()),
                String.valueOf(item.isArchived()),
                item.getSegment(),
                Integer.toString(item.getBookingDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ForecastBatchView> toForecastBatchViews(List<ForecastBatch> items) {
        List<ForecastBatchView> views = new ArrayList<>();
        for (ForecastBatch item : items) {
            views.add(toForecastBatchView(item));
        }
        return views;
    }

    public static double sumForecastBatchView(ForecastBatchView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        double parsedMinimum = Double.parseDouble(view.minimumText());
        int parsedSequence = Integer.parseInt(view.sequence());
        return (double) parsedRevision + parsedMinimum + (double) parsedSequence;
    }
}
