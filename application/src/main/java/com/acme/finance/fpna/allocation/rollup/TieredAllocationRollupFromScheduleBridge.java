package com.acme.finance.fpna.allocation.rollup;

import com.acme.finance.fpna.scenario.ledger.ManualScenarioSchedule;
import com.acme.finance.fpna.scenario.ledger.ScheduledScenarioSummaryPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TieredAllocationRollupFromScheduleBridge {
    private TieredAllocationRollupFromScheduleBridge() {}

    public static Map<String, Double> summarizeManualScenarioSchedulesForRollup(List<ManualScenarioSchedule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ManualScenarioSchedule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveExposure(), Double::sum);
        }
        return totals;
    }

    public static List<TieredAllocationRollup> deriveTieredAllocationRollupsFromSchedule(List<ManualScenarioSchedule> items) {
        List<TieredAllocationRollup> out = new ArrayList<>();
        for (ManualScenarioSchedule item : items) {
            TieredAllocationRollup derived = TieredAllocationRollups.newTieredAllocationRollup(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double projectTieredAllocationRollup(TieredAllocationRollup item) {
        return ScheduledScenarioSummaryPolicies.scheduledScenarioSummaryWeight(5, true);
    }
}
