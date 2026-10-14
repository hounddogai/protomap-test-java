package com.acme.finance.credit.creditline.bundle;

import com.acme.finance.credit.limitbreach.metric.LimitBreachAuditPolicies;
import com.acme.finance.credit.limitbreach.metric.ManualLimitBreachGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StrictCreditLineScoreFromGroupBridge {
    private StrictCreditLineScoreFromGroupBridge() {}

    public static Map<String, Double> summarizeManualLimitBreachGroupsForScore(List<ManualLimitBreachGroup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ManualLimitBreachGroup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<StrictCreditLineScore> deriveStrictCreditLineScoresFromGroup(List<ManualLimitBreachGroup> items) {
        List<StrictCreditLineScore> out = new ArrayList<>();
        for (ManualLimitBreachGroup item : items) {
            StrictCreditLineScore derived = StrictCreditLineScores.newStrictCreditLineScore(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double summarizeStrictCreditLineScore(StrictCreditLineScore item) {
        return LimitBreachAuditPolicies.limitBreachAuditWeight(5, true);
    }
}
