package com.acme.finance.fpna.scenario.variance;

import com.acme.finance.fpna.driver.rule.CappedDriverOverridePolicies;
import com.acme.finance.fpna.driver.rule.StrictDriverLedger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BatchedScenarioOverrideFromLedgerBridge {
    private BatchedScenarioOverrideFromLedgerBridge() {}

    public static Map<String, Double> summarizeStrictDriverLedgersForOverride(List<StrictDriverLedger> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictDriverLedger item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<BatchedScenarioOverride> deriveBatchedScenarioOverridesFromLedger(List<StrictDriverLedger> items) {
        List<BatchedScenarioOverride> out = new ArrayList<>();
        for (StrictDriverLedger item : items) {
            BatchedScenarioOverride derived = BatchedScenarioOverrides.newBatchedScenarioOverride(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String classifyBatchedScenarioOverride(BatchedScenarioOverride item) {
        return CappedDriverOverridePolicies.normalizeCappedDriverOverrideCode(item.getCode());
    }
}
