package com.acme.finance.investor.allocation.allocationvariance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictAllocationCycleViews {
    private StrictAllocationCycleViews() {}

    public static StrictAllocationCycleView toStrictAllocationCycleView(StrictAllocationCycle item) {
        return new StrictAllocationCycleView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Text.truncate(item.getRegion(), 80),
                Integer.toString(item.getEndsAt()),
                Text.truncate(item.getPhone(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictAllocationCycleView> toStrictAllocationCycleViews(List<StrictAllocationCycle> items) {
        List<StrictAllocationCycleView> views = new ArrayList<>();
        for (StrictAllocationCycle item : items) {
            views.add(toStrictAllocationCycleView(item));
        }
        return views;
    }

    public static double sumStrictAllocationCycleView(StrictAllocationCycleView view) {
        double parsedRate = Double.parseDouble(view.rate());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        return parsedRate + (double) parsedEndsAt;
    }
}
