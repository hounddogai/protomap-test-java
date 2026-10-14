package com.acme.finance.credit.limitbreach.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientLimitBreachPreferenceViews {
    private LenientLimitBreachPreferenceViews() {}

    public static LenientLimitBreachPreferenceView toLenientLimitBreachPreferenceView(LenientLimitBreachPreference item) {
        return new LenientLimitBreachPreferenceView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                Integer.toString(item.getCapacity()),
                item.getReviewer(),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientLimitBreachPreferenceView> toLenientLimitBreachPreferenceViews(List<LenientLimitBreachPreference> items) {
        List<LenientLimitBreachPreferenceView> views = new ArrayList<>();
        for (LenientLimitBreachPreference item : items) {
            views.add(toLenientLimitBreachPreferenceView(item));
        }
        return views;
    }

    public static double sumLenientLimitBreachPreferenceView(LenientLimitBreachPreferenceView view) {
        int parsedCapacity = Integer.parseInt(view.capacity());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        int parsedQuantity = Integer.parseInt(view.quantityText());
        return (double) parsedCapacity + (double) parsedBookingDate + (double) parsedQuantity;
    }
}
