package com.acme.finance.leasing.rightofuse.draft;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RightOfUsePreferenceViews {
    private RightOfUsePreferenceViews() {}

    public static RightOfUsePreferenceView toRightOfUsePreferenceView(RightOfUsePreference item) {
        return new RightOfUsePreferenceView(
                item.getCode(),
                item.getName(),
                item.getPhone(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Integer.toString(item.getBookingDate()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RightOfUsePreferenceView> toRightOfUsePreferenceViews(List<RightOfUsePreference> items) {
        List<RightOfUsePreferenceView> views = new ArrayList<>();
        for (RightOfUsePreference item : items) {
            views.add(toRightOfUsePreferenceView(item));
        }
        return views;
    }

    public static double sumRightOfUsePreferenceView(RightOfUsePreferenceView view) {
        double parsedExposure = Double.parseDouble(view.exposureText());
        double parsedRate = Double.parseDouble(view.rate());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        return parsedExposure + parsedRate + (double) parsedBookingDate;
    }
}
