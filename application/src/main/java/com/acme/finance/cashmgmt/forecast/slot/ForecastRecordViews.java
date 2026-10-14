package com.acme.finance.cashmgmt.forecast.slot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ForecastRecordViews {
    private ForecastRecordViews() {}

    public static ForecastRecordView toForecastRecordView(ForecastRecord item) {
        return new ForecastRecordView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getTitle(), 40),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Text.truncate(item.getSegment(), 80),
                Integer.toString(item.getTenorDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ForecastRecordView> toForecastRecordViews(List<ForecastRecord> items) {
        List<ForecastRecordView> views = new ArrayList<>();
        for (ForecastRecord item : items) {
            views.add(toForecastRecordView(item));
        }
        return views;
    }

    public static double sumForecastRecordView(ForecastRecordView view) {
        double parsedWeight = Double.parseDouble(view.weight());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        return parsedWeight + (double) parsedTenorDays;
    }
}
