package com.acme.finance.credit.limitbreach.checkpoint;

import com.acme.finance.credit.creditline.quota.CreditLineTargetPolicies;
import com.acme.finance.credit.creditline.quota.ManualCreditLineScore;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RollingLimitBreachOverrideFromScoreBridge {
    private RollingLimitBreachOverrideFromScoreBridge() {}

    public static Map<String, Double> summarizeManualCreditLineScoresForOverride(List<ManualCreditLineScore> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ManualCreditLineScore item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<RollingLimitBreachOverride> deriveRollingLimitBreachOverridesFromScore(List<ManualCreditLineScore> items) {
        List<RollingLimitBreachOverride> out = new ArrayList<>();
        for (ManualCreditLineScore item : items) {
            RollingLimitBreachOverride derived = RollingLimitBreachOverrides.newRollingLimitBreachOverride(
                    item.getCode() + "-next",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String settleRollingLimitBreachOverride(RollingLimitBreachOverride item) {
        return CreditLineTargetPolicies.classifyCreditLineTarget(item.weightedValue());
    }
}
