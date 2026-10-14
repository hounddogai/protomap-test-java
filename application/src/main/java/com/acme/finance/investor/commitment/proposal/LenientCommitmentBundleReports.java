package com.acme.finance.investor.commitment.proposal;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientCommitmentBundleReports {
    private LenientCommitmentBundleReports() {}

    public static LenientCommitmentBundleReport buildLenientCommitmentBundleReport(String title, List<LenientCommitmentBundle> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LenientCommitmentBundle item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LenientCommitmentBundleReport(title, totals, counts, clock.now());
    }
}
