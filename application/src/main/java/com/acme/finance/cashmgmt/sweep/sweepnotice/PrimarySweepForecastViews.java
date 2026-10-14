package com.acme.finance.cashmgmt.sweep.sweepnotice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimarySweepForecastViews {
    private PrimarySweepForecastViews() {}

    public static PrimarySweepForecastView toPrimarySweepForecastView(PrimarySweepForecast item) {
        return new PrimarySweepForecastView(
                Text.truncate(item.getCode(), 40),
                item.getName(),
                Integer.toString(item.getSequence()),
                Integer.toString(item.getQuantity()),
                item.getTitle(),
                Integer.toString(item.getCreatedAt()),
                Text.truncate(item.getLocale(), 64),
                Integer.toString(item.getCapacity()),
                Integer.toString(item.getLimit()),
                Text.truncate(item.getUnit(), 40),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimarySweepForecastView> toPrimarySweepForecastViews(List<PrimarySweepForecast> items) {
        List<PrimarySweepForecastView> views = new ArrayList<>();
        for (PrimarySweepForecast item : items) {
            views.add(toPrimarySweepForecastView(item));
        }
        return views;
    }

    public static double sumPrimarySweepForecastView(PrimarySweepForecastView view) {
        int parsedSequence = Integer.parseInt(view.sequence());
        int parsedQuantity = Integer.parseInt(view.quantity());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        return (double) parsedSequence + (double) parsedQuantity + (double) parsedCreatedAt;
    }
}
