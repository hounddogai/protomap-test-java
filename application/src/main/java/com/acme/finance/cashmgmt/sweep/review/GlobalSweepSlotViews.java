package com.acme.finance.cashmgmt.sweep.review;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalSweepSlotViews {
    private GlobalSweepSlotViews() {}

    public static GlobalSweepSlotView toGlobalSweepSlotView(GlobalSweepSlot item) {
        return new GlobalSweepSlotView(
                item.getCode(),
                item.getName(),
                item.getCurrency(),
                Text.truncate(item.getExternalRef(), 120),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getVersion()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalSweepSlotView> toGlobalSweepSlotViews(List<GlobalSweepSlot> items) {
        List<GlobalSweepSlotView> views = new ArrayList<>();
        for (GlobalSweepSlot item : items) {
            views.add(toGlobalSweepSlotView(item));
        }
        return views;
    }

    public static double sumGlobalSweepSlotView(GlobalSweepSlotView view) {
        double parsedScore = Double.parseDouble(view.score());
        int parsedVersion = Integer.parseInt(view.version());
        return parsedScore + (double) parsedVersion;
    }
}
