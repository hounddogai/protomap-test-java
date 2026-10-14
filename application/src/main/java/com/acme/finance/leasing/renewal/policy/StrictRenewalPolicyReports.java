package com.acme.finance.leasing.renewal.policy;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictRenewalPolicyReports {
    private StrictRenewalPolicyReports() {}

    public static StrictRenewalPolicyReport buildStrictRenewalPolicyReport(String title, List<StrictRenewalPolicy> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (StrictRenewalPolicy item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new StrictRenewalPolicyReport(title, totals, counts, clock.now());
    }
}
