package com.acme.finance.cashmgmt.forecast.forecastreservation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingForecastRecordViews {
    private RollingForecastRecordViews() {}

    public static RollingForecastRecordView toRollingForecastRecordView(RollingForecastRecord item) {
        return new RollingForecastRecordView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getPriority()),
                Text.truncate(item.getChecksum(), 40),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getCapacity()),
                item.getLedgerCode(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Integer.toString(item.getVersion()),
                item.getExternalRef(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingForecastRecordView> toRollingForecastRecordViews(List<RollingForecastRecord> items) {
        List<RollingForecastRecordView> views = new ArrayList<>();
        for (RollingForecastRecord item : items) {
            views.add(toRollingForecastRecordView(item));
        }
        return views;
    }

    public static double sumRollingForecastRecordView(RollingForecastRecordView view) {
        int parsedPriority = Integer.parseInt(view.priority());
        double parsedScore = Double.parseDouble(view.score());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return (double) parsedPriority + parsedScore + (double) parsedCapacity;
    }
}
