package com.acme.finance.fpna.driver.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredDriverBaselineViews {
    private TieredDriverBaselineViews() {}

    public static TieredDriverBaselineView toTieredDriverBaselineView(TieredDriverBaseline item) {
        return new TieredDriverBaselineView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                String.valueOf(item.isPinned()),
                item.getSummary(),
                Integer.toString(item.getDurationMinutes()),
                Integer.toString(item.getBookingDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredDriverBaselineView> toTieredDriverBaselineViews(List<TieredDriverBaseline> items) {
        List<TieredDriverBaselineView> views = new ArrayList<>();
        for (TieredDriverBaseline item : items) {
            views.add(toTieredDriverBaselineView(item));
        }
        return views;
    }

    public static double sumTieredDriverBaselineView(TieredDriverBaselineView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutesText());
        int parsedBookingDate = Integer.parseInt(view.bookingDateText());
        return (double) parsedDurationMinutes + (double) parsedBookingDate;
    }
}
