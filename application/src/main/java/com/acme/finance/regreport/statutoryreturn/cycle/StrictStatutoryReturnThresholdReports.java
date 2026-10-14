package com.acme.finance.regreport.statutoryreturn.cycle;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictStatutoryReturnThresholdReports {
    private StrictStatutoryReturnThresholdReports() {}

    public static StrictStatutoryReturnThresholdReport buildStrictStatutoryReturnThresholdReport(String title, List<StrictStatutoryReturnThreshold> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (StrictStatutoryReturnThreshold item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new StrictStatutoryReturnThresholdReport(title, totals, counts, clock.now());
    }
}
