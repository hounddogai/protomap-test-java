package com.acme.finance.credit.covenant.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingCovenantCycleViews {
    private RollingCovenantCycleViews() {}

    public static RollingCovenantCycleView toRollingCovenantCycleView(RollingCovenantCycle item) {
        return new RollingCovenantCycleView(
                item.getCode(),
                item.getName(),
                Text.truncate(item.getCostCenter(), 80),
                Text.truncate(item.getRegion(), 80),
                item.getLabel(),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingCovenantCycleView> toRollingCovenantCycleViews(List<RollingCovenantCycle> items) {
        List<RollingCovenantCycleView> views = new ArrayList<>();
        for (RollingCovenantCycle item : items) {
            views.add(toRollingCovenantCycleView(item));
        }
        return views;
    }

    public static double sumRollingCovenantCycleView(RollingCovenantCycleView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return (double) parsedDurationMinutes;
    }
}
