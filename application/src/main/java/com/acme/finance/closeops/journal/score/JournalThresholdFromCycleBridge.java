package com.acme.finance.closeops.journal.score;

import com.acme.finance.closeops.elimination.cycle.EliminationCycle;
import com.acme.finance.closeops.elimination.cycle.EliminationVariancePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class JournalThresholdFromCycleBridge {
    private JournalThresholdFromCycleBridge() {}

    public static Map<String, Double> summarizeEliminationCyclesForThreshold(List<EliminationCycle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (EliminationCycle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<JournalThreshold> deriveJournalThresholdsFromCycle(List<EliminationCycle> items) {
        List<JournalThreshold> out = new ArrayList<>();
        for (EliminationCycle item : items) {
            JournalThreshold derived = JournalThresholds.newJournalThreshold(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String computeJournalThreshold(JournalThreshold item) {
        return EliminationVariancePolicies.classifyEliminationVariance(item.measuredValue());
    }
}
