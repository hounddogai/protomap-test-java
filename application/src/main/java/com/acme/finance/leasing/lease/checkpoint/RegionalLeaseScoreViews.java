package com.acme.finance.leasing.lease.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalLeaseScoreViews {
    private RegionalLeaseScoreViews() {}

    public static RegionalLeaseScoreView toRegionalLeaseScoreView(RegionalLeaseScore item) {
        return new RegionalLeaseScoreView(
                Text.truncate(item.getCode(), 64),
                item.getName(),
                item.getOwnerId(),
                Integer.toString(item.getBookingDate()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Integer.toString(item.getEndsAt()),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalLeaseScoreView> toRegionalLeaseScoreViews(List<RegionalLeaseScore> items) {
        List<RegionalLeaseScoreView> views = new ArrayList<>();
        for (RegionalLeaseScore item : items) {
            views.add(toRegionalLeaseScoreView(item));
        }
        return views;
    }

    public static double sumRegionalLeaseScoreView(RegionalLeaseScoreView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        double parsedMargin = Double.parseDouble(view.margin());
        double parsedPrincipal = Double.parseDouble(view.principalText());
        return (double) parsedBookingDate + parsedMargin + parsedPrincipal;
    }
}
