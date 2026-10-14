package com.acme.finance.taxops.withholding.withholdingrule;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientWithholdingSlotReports {
    private LenientWithholdingSlotReports() {}

    public static LenientWithholdingSlotReport buildLenientWithholdingSlotReport(String title, List<LenientWithholdingSlot> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LenientWithholdingSlot item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LenientWithholdingSlotReport(title, totals, counts, clock.now());
    }
}
