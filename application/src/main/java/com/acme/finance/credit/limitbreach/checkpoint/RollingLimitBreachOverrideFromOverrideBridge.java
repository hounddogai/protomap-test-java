package com.acme.finance.credit.limitbreach.checkpoint;

import com.acme.finance.credit.limitbreach.breachgroup.LimitBreachOverride;
import com.acme.finance.credit.limitbreach.breachgroup.LimitBreachOverridePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RollingLimitBreachOverrideFromOverrideBridge {
    private RollingLimitBreachOverrideFromOverrideBridge() {}

    public static Map<String, Double> summarizeLimitBreachOverridesForOverride(List<LimitBreachOverride> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LimitBreachOverride item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<RollingLimitBreachOverride> deriveRollingLimitBreachOverridesFromOverride(List<LimitBreachOverride> items) {
        List<RollingLimitBreachOverride> out = new ArrayList<>();
        for (LimitBreachOverride item : items) {
            RollingLimitBreachOverride derived = RollingLimitBreachOverrides.newRollingLimitBreachOverride(
                    item.getCode() + "-draft",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String scoreRollingLimitBreachOverride(RollingLimitBreachOverride item) {
        return LimitBreachOverridePolicies.normalizeLimitBreachOverrideCode(item.getCode());
    }
}
