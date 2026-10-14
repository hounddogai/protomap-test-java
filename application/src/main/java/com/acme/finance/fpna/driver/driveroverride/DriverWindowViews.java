package com.acme.finance.fpna.driver.driveroverride;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DriverWindowViews {
    private DriverWindowViews() {}

    public static DriverWindowView toDriverWindowView(DriverWindow item) {
        return new DriverWindowView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Integer.toString(item.getVersion()),
                item.getUnit(),
                Integer.toString(item.getRevision()),
                item.getLocale(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DriverWindowView> toDriverWindowViews(List<DriverWindow> items) {
        List<DriverWindowView> views = new ArrayList<>();
        for (DriverWindow item : items) {
            views.add(toDriverWindowView(item));
        }
        return views;
    }

    public static double sumDriverWindowView(DriverWindowView view) {
        double parsedBudget = Double.parseDouble(view.budget());
        double parsedRate = Double.parseDouble(view.rate());
        int parsedVersion = Integer.parseInt(view.versionText());
        return parsedBudget + parsedRate + (double) parsedVersion;
    }
}
