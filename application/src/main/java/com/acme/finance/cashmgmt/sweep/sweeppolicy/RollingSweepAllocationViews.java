package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingSweepAllocationViews {
    private RollingSweepAllocationViews() {}

    public static RollingSweepAllocationView toRollingSweepAllocationView(RollingSweepAllocation item) {
        return new RollingSweepAllocationView(
                Text.truncate(item.getCode(), 120),
                item.getTitle(),
                Integer.toString(item.getExpiresAt()),
                Text.truncate(item.getRegion(), 80),
                item.getCategory(),
                item.getChecksum(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingSweepAllocationView> toRollingSweepAllocationViews(List<RollingSweepAllocation> items) {
        List<RollingSweepAllocationView> views = new ArrayList<>();
        for (RollingSweepAllocation item : items) {
            views.add(toRollingSweepAllocationView(item));
        }
        return views;
    }

    public static double sumRollingSweepAllocationView(RollingSweepAllocationView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        double parsedRatio = Double.parseDouble(view.ratioText());
        return (double) parsedExpiresAt + parsedRatio;
    }
}
