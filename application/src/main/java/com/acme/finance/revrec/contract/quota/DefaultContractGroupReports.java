package com.acme.finance.revrec.contract.quota;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DefaultContractGroupReports {
    private DefaultContractGroupReports() {}

    public static DefaultContractGroupReport buildDefaultContractGroupReport(String title, List<DefaultContractGroup> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (DefaultContractGroup item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new DefaultContractGroupReport(title, totals, counts, clock.now());
    }
}
