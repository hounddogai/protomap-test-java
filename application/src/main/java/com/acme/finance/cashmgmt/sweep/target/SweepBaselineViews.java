package com.acme.finance.cashmgmt.sweep.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SweepBaselineViews {
    private SweepBaselineViews() {}

    public static SweepBaselineView toSweepBaselineView(SweepBaseline item) {
        return new SweepBaselineView(
                Text.truncate(item.getCode(), 64),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                item.getCurrency(),
                item.getChecksum(),
                Text.truncate(item.getDescription(), 120),
                item.getOwnerId(),
                Text.truncate(item.getGlAccount(), 40),
                item.getContactEmail(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SweepBaselineView> toSweepBaselineViews(List<SweepBaseline> items) {
        List<SweepBaselineView> views = new ArrayList<>();
        for (SweepBaseline item : items) {
            views.add(toSweepBaselineView(item));
        }
        return views;
    }

    public static double sumSweepBaselineView(SweepBaselineView view) {
        double parsedExposure = Double.parseDouble(view.exposure());
        return parsedExposure;
    }
}
