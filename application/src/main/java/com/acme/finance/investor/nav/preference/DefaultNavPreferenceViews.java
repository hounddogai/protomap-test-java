package com.acme.finance.investor.nav.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultNavPreferenceViews {
    private DefaultNavPreferenceViews() {}

    public static DefaultNavPreferenceView toDefaultNavPreferenceView(DefaultNavPreference item) {
        return new DefaultNavPreferenceView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getValueDate()),
                Integer.toString(item.getEndsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultNavPreferenceView> toDefaultNavPreferenceViews(List<DefaultNavPreference> items) {
        List<DefaultNavPreferenceView> views = new ArrayList<>();
        for (DefaultNavPreference item : items) {
            views.add(toDefaultNavPreferenceView(item));
        }
        return views;
    }

    public static double sumDefaultNavPreferenceView(DefaultNavPreferenceView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        int parsedValueDate = Integer.parseInt(view.valueDateText());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        return (double) parsedBookingDate + (double) parsedValueDate + (double) parsedEndsAt;
    }
}
