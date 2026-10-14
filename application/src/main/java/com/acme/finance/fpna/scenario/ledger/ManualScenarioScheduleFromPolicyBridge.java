package com.acme.finance.fpna.scenario.ledger;

import com.acme.finance.fpna.variance.target.TieredVariancePolicy;
import com.acme.finance.fpna.variance.target.TieredVariancePolicyPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualScenarioScheduleFromPolicyBridge {
    private ManualScenarioScheduleFromPolicyBridge() {}

    public static Map<String, Double> summarizeTieredVariancePoliciesForSchedule(List<TieredVariancePolicy> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TieredVariancePolicy item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<ManualScenarioSchedule> deriveManualScenarioSchedulesFromPolicy(List<TieredVariancePolicy> items) {
        List<ManualScenarioSchedule> out = new ArrayList<>();
        for (TieredVariancePolicy item : items) {
            ManualScenarioSchedule derived = ManualScenarioSchedules.newManualScenarioSchedule(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String settleManualScenarioSchedule(ManualScenarioSchedule item) {
        return TieredVariancePolicyPolicies.classifyTieredVariancePolicy(item.effectiveExposure());
    }
}
