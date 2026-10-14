package com.acme.finance.investor.allocation.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledAllocationCycleViews {
    private ScheduledAllocationCycleViews() {}

    public static ScheduledAllocationCycleView toScheduledAllocationCycleView(ScheduledAllocationCycle item) {
        return new ScheduledAllocationCycleView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getEndsAt()),
                Text.truncate(item.getOwnerId(), 40),
                item.getChecksum(),
                item.getCounterparty(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledAllocationCycleView> toScheduledAllocationCycleViews(List<ScheduledAllocationCycle> items) {
        List<ScheduledAllocationCycleView> views = new ArrayList<>();
        for (ScheduledAllocationCycle item : items) {
            views.add(toScheduledAllocationCycleView(item));
        }
        return views;
    }

    public static double sumScheduledAllocationCycleView(ScheduledAllocationCycleView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAtText());
        return (double) parsedEndsAt;
    }
}
