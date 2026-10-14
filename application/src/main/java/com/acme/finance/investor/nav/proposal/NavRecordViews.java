package com.acme.finance.investor.nav.proposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class NavRecordViews {
    private NavRecordViews() {}

    public static NavRecordView toNavRecordView(NavRecord item) {
        return new NavRecordView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Integer.toString(item.getBookingDate()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<NavRecordView> toNavRecordViews(List<NavRecord> items) {
        List<NavRecordView> views = new ArrayList<>();
        for (NavRecord item : items) {
            views.add(toNavRecordView(item));
        }
        return views;
    }

    public static double sumNavRecordView(NavRecordView view) {
        double parsedThreshold = Double.parseDouble(view.thresholdText());
        double parsedExposure = Double.parseDouble(view.exposureText());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        return parsedThreshold + parsedExposure + (double) parsedBookingDate;
    }
}
