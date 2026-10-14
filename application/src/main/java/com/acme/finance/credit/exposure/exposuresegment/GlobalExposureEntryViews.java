package com.acme.finance.credit.exposure.exposuresegment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalExposureEntryViews {
    private GlobalExposureEntryViews() {}

    public static GlobalExposureEntryView toGlobalExposureEntryView(GlobalExposureEntry item) {
        return new GlobalExposureEntryView(
                item.getCode(),
                item.getName(),
                item.getCountry(),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.isVisible()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalExposureEntryView> toGlobalExposureEntryViews(List<GlobalExposureEntry> items) {
        List<GlobalExposureEntryView> views = new ArrayList<>();
        for (GlobalExposureEntry item : items) {
            views.add(toGlobalExposureEntryView(item));
        }
        return views;
    }

    public static double sumGlobalExposureEntryView(GlobalExposureEntryView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        double parsedRatio = Double.parseDouble(view.ratio());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return (double) parsedQuantity + parsedRatio + parsedInterestRate;
    }
}
