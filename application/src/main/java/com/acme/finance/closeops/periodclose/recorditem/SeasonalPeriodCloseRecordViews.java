package com.acme.finance.closeops.periodclose.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalPeriodCloseRecordViews {
    private SeasonalPeriodCloseRecordViews() {}

    public static SeasonalPeriodCloseRecordView toSeasonalPeriodCloseRecordView(SeasonalPeriodCloseRecord item) {
        return new SeasonalPeriodCloseRecordView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Integer.toString(item.getValueDate()),
                Text.truncate(item.getChecksum(), 64),
                item.getReviewer(),
                Text.truncate(item.getLocale(), 120),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalPeriodCloseRecordView> toSeasonalPeriodCloseRecordViews(List<SeasonalPeriodCloseRecord> items) {
        List<SeasonalPeriodCloseRecordView> views = new ArrayList<>();
        for (SeasonalPeriodCloseRecord item : items) {
            views.add(toSeasonalPeriodCloseRecordView(item));
        }
        return views;
    }

    public static double sumSeasonalPeriodCloseRecordView(SeasonalPeriodCloseRecordView view) {
        double parsedExposure = Double.parseDouble(view.exposureText());
        int parsedValueDate = Integer.parseInt(view.valueDateText());
        double parsedMinimum = Double.parseDouble(view.minimum());
        return parsedExposure + (double) parsedValueDate + parsedMinimum;
    }
}
