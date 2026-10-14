package com.acme.finance.leasing.remeasurement.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RemeasurementWindowViews {
    private RemeasurementWindowViews() {}

    public static RemeasurementWindowView toRemeasurementWindowView(RemeasurementWindow item) {
        return new RemeasurementWindowView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                Integer.toString(item.getWindowDays()),
                item.getGlAccount(),
                item.getOwnerId(),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RemeasurementWindowView> toRemeasurementWindowViews(List<RemeasurementWindow> items) {
        List<RemeasurementWindowView> views = new ArrayList<>();
        for (RemeasurementWindow item : items) {
            views.add(toRemeasurementWindowView(item));
        }
        return views;
    }

    public static double sumRemeasurementWindowView(RemeasurementWindowView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDaysText());
        int parsedQuantity = Integer.parseInt(view.quantity());
        return (double) parsedWindowDays + (double) parsedQuantity;
    }
}
