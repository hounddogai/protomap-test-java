package com.acme.finance.fpna.driver.agreement;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DriverMappingViews {
    private DriverMappingViews() {}

    public static DriverMappingView toDriverMappingView(DriverMapping item) {
        return new DriverMappingView(
                item.getCode(),
                item.getTitle(),
                item.getEntityCode(),
                item.getExternalRef(),
                Integer.toString(item.getCreatedAt()),
                Integer.toString(item.getUpdatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DriverMappingView> toDriverMappingViews(List<DriverMapping> items) {
        List<DriverMappingView> views = new ArrayList<>();
        for (DriverMapping item : items) {
            views.add(toDriverMappingView(item));
        }
        return views;
    }

    public static double sumDriverMappingView(DriverMappingView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        double parsedCost = Double.parseDouble(view.costText());
        return (double) parsedCreatedAt + (double) parsedUpdatedAt + parsedCost;
    }
}
