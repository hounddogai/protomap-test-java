package com.acme.finance.credit.covenant.allocation;

import com.acme.finance.credit.limitbreach.baseline.LimitBreachBaseline;
import com.acme.finance.credit.limitbreach.baseline.PendingLimitBreachDigestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CovenantPolicyFromBaselineBridge {
    private CovenantPolicyFromBaselineBridge() {}

    public static Map<String, Double> summarizeLimitBreachBaselinesForPolicy(List<LimitBreachBaseline> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LimitBreachBaseline item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<CovenantPolicy> deriveCovenantPoliciesFromBaseline(List<LimitBreachBaseline> items) {
        List<CovenantPolicy> out = new ArrayList<>();
        for (LimitBreachBaseline item : items) {
            CovenantPolicy derived = CovenantPolicies.newCovenantPolicy(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String projectCovenantPolicy(CovenantPolicy item) {
        return PendingLimitBreachDigestPolicies.normalizePendingLimitBreachDigestCode(item.getCode());
    }
}
