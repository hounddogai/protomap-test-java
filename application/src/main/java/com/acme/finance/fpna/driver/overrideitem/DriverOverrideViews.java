package com.acme.finance.fpna.driver.overrideitem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DriverOverrideViews {
    private DriverOverrideViews() {}

    public static DriverOverrideView toDriverOverrideView(DriverOverride item) {
        return new DriverOverrideView(
                item.getCode(),
                item.getTitle(),
                item.getReviewer(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                item.getOwnerId(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DriverOverrideView> toDriverOverrideViews(List<DriverOverride> items) {
        List<DriverOverrideView> views = new ArrayList<>();
        for (DriverOverride item : items) {
            views.add(toDriverOverrideView(item));
        }
        return views;
    }

    public static double sumDriverOverrideView(DriverOverrideView view) {
        double parsedMinimum = Double.parseDouble(view.minimum());
        return parsedMinimum;
    }
}
