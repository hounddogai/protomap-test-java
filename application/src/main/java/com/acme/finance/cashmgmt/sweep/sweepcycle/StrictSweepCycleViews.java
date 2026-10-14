package com.acme.finance.cashmgmt.sweep.sweepcycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictSweepCycleViews {
    private StrictSweepCycleViews() {}

    public static StrictSweepCycleView toStrictSweepCycleView(StrictSweepCycle item) {
        return new StrictSweepCycleView(
                item.getCode(),
                Text.truncate(item.getTitle(), 40),
                String.valueOf(item.isVisible()),
                item.getLabel(),
                item.getChecksum(),
                item.getCategory(),
                item.getReviewer(),
                String.valueOf(item.isActive()),
                Integer.toString(item.getWindowDays()),
                Text.truncate(item.getPhone(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictSweepCycleView> toStrictSweepCycleViews(List<StrictSweepCycle> items) {
        List<StrictSweepCycleView> views = new ArrayList<>();
        for (StrictSweepCycle item : items) {
            views.add(toStrictSweepCycleView(item));
        }
        return views;
    }

    public static double sumStrictSweepCycleView(StrictSweepCycleView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        return (double) parsedWindowDays;
    }
}
