package com.acme.finance.revrec.contract.bundle;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientContractBundleReports {
    private LenientContractBundleReports() {}

    public static LenientContractBundleReport buildLenientContractBundleReport(String title, List<LenientContractBundle> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LenientContractBundle item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LenientContractBundleReport(title, totals, counts, clock.now());
    }
}
