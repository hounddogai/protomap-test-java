package com.acme.finance.credit.collateral.segment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientCollateralDigestReports {
    private LenientCollateralDigestReports() {}

    public static LenientCollateralDigestReport buildLenientCollateralDigestReport(String title, List<LenientCollateralDigest> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LenientCollateralDigest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LenientCollateralDigestReport(title, totals, counts, clock.now());
    }
}
