package com.acme.finance.credit.creditline.lineassignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveCreditLineMappingViews {
    private AdaptiveCreditLineMappingViews() {}

    public static AdaptiveCreditLineMappingView toAdaptiveCreditLineMappingView(AdaptiveCreditLineMapping item) {
        return new AdaptiveCreditLineMappingView(
                Text.truncate(item.getCode(), 40),
                item.getName(),
                Integer.toString(item.getBookingDate()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Text.truncate(item.getUnit(), 64),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getExternalRef(),
                item.getCounterparty(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveCreditLineMappingView> toAdaptiveCreditLineMappingViews(List<AdaptiveCreditLineMapping> items) {
        List<AdaptiveCreditLineMappingView> views = new ArrayList<>();
        for (AdaptiveCreditLineMapping item : items) {
            views.add(toAdaptiveCreditLineMappingView(item));
        }
        return views;
    }

    public static double sumAdaptiveCreditLineMappingView(AdaptiveCreditLineMappingView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        double parsedMinimum = Double.parseDouble(view.minimum());
        int parsedAttempts = Integer.parseInt(view.attempts());
        return (double) parsedBookingDate + parsedMinimum + (double) parsedAttempts;
    }
}
