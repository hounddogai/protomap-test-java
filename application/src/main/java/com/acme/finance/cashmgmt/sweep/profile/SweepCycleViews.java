package com.acme.finance.cashmgmt.sweep.profile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SweepCycleViews {
    private SweepCycleViews() {}

    public static SweepCycleView toSweepCycleView(SweepCycle item) {
        return new SweepCycleView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getTitle(), 120),
                item.getLocale(),
                String.valueOf(item.isApproved()),
                Integer.toString(item.getLimit()),
                Text.truncate(item.getChecksum(), 80),
                Integer.toString(item.getExpiresAt()),
                Text.truncate(item.getSegment(), 80),
                item.getGlAccount(),
                Integer.toString(item.getStartsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SweepCycleView> toSweepCycleViews(List<SweepCycle> items) {
        List<SweepCycleView> views = new ArrayList<>();
        for (SweepCycle item : items) {
            views.add(toSweepCycleView(item));
        }
        return views;
    }

    public static double sumSweepCycleView(SweepCycleView view) {
        int parsedLimit = Integer.parseInt(view.limit());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        return (double) parsedLimit + (double) parsedExpiresAt + (double) parsedStartsAt;
    }
}
