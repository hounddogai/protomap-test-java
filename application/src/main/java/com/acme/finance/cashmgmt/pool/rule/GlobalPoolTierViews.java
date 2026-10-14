package com.acme.finance.cashmgmt.pool.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalPoolTierViews {
    private GlobalPoolTierViews() {}

    public static GlobalPoolTierView toGlobalPoolTierView(GlobalPoolTier item) {
        return new GlobalPoolTierView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getDurationMinutes()),
                Text.truncate(item.getTitle(), 80),
                item.getCounterparty(),
                Integer.toString(item.getBookingDate()),
                item.getContactEmail(),
                Text.truncate(item.getOwnerId(), 40),
                String.valueOf(item.isPinned()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalPoolTierView> toGlobalPoolTierViews(List<GlobalPoolTier> items) {
        List<GlobalPoolTierView> views = new ArrayList<>();
        for (GlobalPoolTier item : items) {
            views.add(toGlobalPoolTierView(item));
        }
        return views;
    }

    public static double sumGlobalPoolTierView(GlobalPoolTierView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutesText());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        return (double) parsedDurationMinutes + (double) parsedBookingDate;
    }
}
