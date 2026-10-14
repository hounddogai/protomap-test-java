package com.acme.finance.credit.exposure.exposuresnapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalExposureSnapshotViews {
    private RegionalExposureSnapshotViews() {}

    public static RegionalExposureSnapshotView toRegionalExposureSnapshotView(RegionalExposureSnapshot item) {
        return new RegionalExposureSnapshotView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                item.getReviewer(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalExposureSnapshotView> toRegionalExposureSnapshotViews(List<RegionalExposureSnapshot> items) {
        List<RegionalExposureSnapshotView> views = new ArrayList<>();
        for (RegionalExposureSnapshot item : items) {
            views.add(toRegionalExposureSnapshotView(item));
        }
        return views;
    }

    public static double sumRegionalExposureSnapshotView(RegionalExposureSnapshotView view) {
        double parsedExposure = Double.parseDouble(view.exposureText());
        double parsedMinimum = Double.parseDouble(view.minimum());
        return parsedExposure + parsedMinimum;
    }
}
