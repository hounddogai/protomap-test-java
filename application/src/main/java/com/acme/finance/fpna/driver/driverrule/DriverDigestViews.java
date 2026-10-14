package com.acme.finance.fpna.driver.driverrule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DriverDigestViews {
    private DriverDigestViews() {}

    public static DriverDigestView toDriverDigestView(DriverDigest item) {
        return new DriverDigestView(
                item.getCode(),
                item.getLabel(),
                item.getCounterparty(),
                item.getGlAccount(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DriverDigestView> toDriverDigestViews(List<DriverDigest> items) {
        List<DriverDigestView> views = new ArrayList<>();
        for (DriverDigest item : items) {
            views.add(toDriverDigestView(item));
        }
        return views;
    }

    public static double sumDriverDigestView(DriverDigestView view) {
        double parsedExposure = Double.parseDouble(view.exposure());
        return parsedExposure;
    }
}
