package com.acme.finance.credit.covenant.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CovenantThresholdViews {
    private CovenantThresholdViews() {}

    public static CovenantThresholdView toCovenantThresholdView(CovenantThreshold item) {
        return new CovenantThresholdView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getLabel(), 40),
                item.getCostCenter(),
                item.getRegion(),
                Integer.toString(item.getDurationMinutes()),
                item.getSegment(),
                item.getCounterparty(),
                item.getPhone(),
                Text.truncate(item.getReviewer(), 80),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CovenantThresholdView> toCovenantThresholdViews(List<CovenantThreshold> items) {
        List<CovenantThresholdView> views = new ArrayList<>();
        for (CovenantThreshold item : items) {
            views.add(toCovenantThresholdView(item));
        }
        return views;
    }

    public static double sumCovenantThresholdView(CovenantThresholdView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutesText());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return (double) parsedDurationMinutes + (double) parsedCapacity;
    }
}
