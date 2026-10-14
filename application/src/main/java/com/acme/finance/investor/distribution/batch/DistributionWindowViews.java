package com.acme.finance.investor.distribution.batch;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DistributionWindowViews {
    private DistributionWindowViews() {}

    public static DistributionWindowView toDistributionWindowView(DistributionWindow item) {
        return new DistributionWindowView(
                item.getCode(),
                item.getTitle(),
                item.getCounterparty(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getCostCenter(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DistributionWindowView> toDistributionWindowViews(List<DistributionWindow> items) {
        List<DistributionWindowView> views = new ArrayList<>();
        for (DistributionWindow item : items) {
            views.add(toDistributionWindowView(item));
        }
        return views;
    }

    public static double sumDistributionWindowView(DistributionWindowView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValueText());
        double parsedExposure = Double.parseDouble(view.exposure());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        return parsedFloorValue + parsedExposure + (double) parsedGraceDays;
    }
}
