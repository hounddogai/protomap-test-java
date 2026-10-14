package com.acme.finance.investor.commitment.cycle;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientCommitmentCycleReports {
    private LenientCommitmentCycleReports() {}

    public static LenientCommitmentCycleReport buildLenientCommitmentCycleReport(String title, List<LenientCommitmentCycle> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LenientCommitmentCycle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LenientCommitmentCycleReport(title, totals, counts, clock.now());
    }
}
