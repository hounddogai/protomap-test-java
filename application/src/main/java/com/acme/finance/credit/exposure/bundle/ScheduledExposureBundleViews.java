package com.acme.finance.credit.exposure.bundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledExposureBundleViews {
    private ScheduledExposureBundleViews() {}

    public static ScheduledExposureBundleView toScheduledExposureBundleView(ScheduledExposureBundle item) {
        return new ScheduledExposureBundleView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getRevision()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledExposureBundleView> toScheduledExposureBundleViews(List<ScheduledExposureBundle> items) {
        List<ScheduledExposureBundleView> views = new ArrayList<>();
        for (ScheduledExposureBundle item : items) {
            views.add(toScheduledExposureBundleView(item));
        }
        return views;
    }

    public static double sumScheduledExposureBundleView(ScheduledExposureBundleView view) {
        double parsedRatio = Double.parseDouble(view.ratioText());
        double parsedExposure = Double.parseDouble(view.exposure());
        double parsedPrincipal = Double.parseDouble(view.principal());
        return parsedRatio + parsedExposure + parsedPrincipal;
    }
}
