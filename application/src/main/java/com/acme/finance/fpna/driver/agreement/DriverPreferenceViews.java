package com.acme.finance.fpna.driver.agreement;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DriverPreferenceViews {
    private DriverPreferenceViews() {}

    public static DriverPreferenceView toDriverPreferenceView(DriverPreference item) {
        return new DriverPreferenceView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getGraceDays()),
                item.getCountry(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Integer.toString(item.getPriority()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Integer.toString(item.getStartsAt()),
                Integer.toString(item.getWindowDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DriverPreferenceView> toDriverPreferenceViews(List<DriverPreference> items) {
        List<DriverPreferenceView> views = new ArrayList<>();
        for (DriverPreference item : items) {
            views.add(toDriverPreferenceView(item));
        }
        return views;
    }

    public static double sumDriverPreferenceView(DriverPreferenceView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDaysText());
        double parsedDiscount = Double.parseDouble(view.discount());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return (double) parsedGraceDays + parsedDiscount + parsedFloorValue;
    }
}
