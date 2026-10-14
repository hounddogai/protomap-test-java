package com.acme.finance.cashmgmt.sweep.overrideitem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SweepOverrideViews {
    private SweepOverrideViews() {}

    public static SweepOverrideView toSweepOverrideView(SweepOverride item) {
        return new SweepOverrideView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                item.getOwnerId(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SweepOverrideView> toSweepOverrideViews(List<SweepOverride> items) {
        List<SweepOverrideView> views = new ArrayList<>();
        for (SweepOverride item : items) {
            views.add(toSweepOverrideView(item));
        }
        return views;
    }

    public static double sumSweepOverrideView(SweepOverrideView view) {
        double parsedThreshold = Double.parseDouble(view.threshold());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        return parsedThreshold + parsedFxRate;
    }
}
