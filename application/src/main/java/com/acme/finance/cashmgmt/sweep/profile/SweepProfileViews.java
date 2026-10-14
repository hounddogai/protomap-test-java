package com.acme.finance.cashmgmt.sweep.profile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SweepProfileViews {
    private SweepProfileViews() {}

    public static SweepProfileView toSweepProfileView(SweepProfile item) {
        return new SweepProfileView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getBookingDate()),
                Text.truncate(item.getDescription(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SweepProfileView> toSweepProfileViews(List<SweepProfile> items) {
        List<SweepProfileView> views = new ArrayList<>();
        for (SweepProfile item : items) {
            views.add(toSweepProfileView(item));
        }
        return views;
    }

    public static double sumSweepProfileView(SweepProfileView view) {
        double parsedMargin = Double.parseDouble(view.margin());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        return parsedMargin + (double) parsedBookingDate;
    }
}
