package com.acme.finance.taxops.withholding.manifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveWithholdingThresholdViews {
    private AdaptiveWithholdingThresholdViews() {}

    public static AdaptiveWithholdingThresholdView toAdaptiveWithholdingThresholdView(AdaptiveWithholdingThreshold item) {
        return new AdaptiveWithholdingThresholdView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                Integer.toString(item.getStartsAt()),
                Integer.toString(item.getTenorDays()),
                item.getTimezone(),
                Integer.toString(item.getBookingDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveWithholdingThresholdView> toAdaptiveWithholdingThresholdViews(List<AdaptiveWithholdingThreshold> items) {
        List<AdaptiveWithholdingThresholdView> views = new ArrayList<>();
        for (AdaptiveWithholdingThreshold item : items) {
            views.add(toAdaptiveWithholdingThresholdView(item));
        }
        return views;
    }

    public static double sumAdaptiveWithholdingThresholdView(AdaptiveWithholdingThresholdView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        int parsedBookingDate = Integer.parseInt(view.bookingDateText());
        return (double) parsedStartsAt + (double) parsedTenorDays + (double) parsedBookingDate;
    }
}
