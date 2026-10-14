package com.acme.finance.leasing.rightofuse.userollup;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RightOfUsePolicyReports {
    private RightOfUsePolicyReports() {}

    public static RightOfUsePolicyReport buildRightOfUsePolicyReport(String title, List<RightOfUsePolicy> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RightOfUsePolicy item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RightOfUsePolicyReport(title, totals, counts, clock.now());
    }
}
