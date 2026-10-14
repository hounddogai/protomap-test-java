package com.acme.finance.leasing.renewal.exception;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientRenewalProfileReports {
    private LenientRenewalProfileReports() {}

    public static LenientRenewalProfileReport buildLenientRenewalProfileReport(String title, List<LenientRenewalProfile> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LenientRenewalProfile item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LenientRenewalProfileReport(title, totals, counts, clock.now());
    }
}
