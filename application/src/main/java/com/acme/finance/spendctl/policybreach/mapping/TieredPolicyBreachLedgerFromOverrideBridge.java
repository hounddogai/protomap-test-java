package com.acme.finance.spendctl.policybreach.mapping;

import com.acme.finance.spendctl.policybreach.overrideitem.PolicyBreachCyclePolicies;
import com.acme.finance.spendctl.policybreach.overrideitem.PrimaryPolicyBreachOverride;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TieredPolicyBreachLedgerFromOverrideBridge {
    private TieredPolicyBreachLedgerFromOverrideBridge() {}

    public static Map<String, Double> summarizePrimaryPolicyBreachOverridesForLedger(List<PrimaryPolicyBreachOverride> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PrimaryPolicyBreachOverride item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<TieredPolicyBreachLedger> deriveTieredPolicyBreachLedgersFromOverride(List<PrimaryPolicyBreachOverride> items) {
        List<TieredPolicyBreachLedger> out = new ArrayList<>();
        for (PrimaryPolicyBreachOverride item : items) {
            TieredPolicyBreachLedger derived = TieredPolicyBreachLedgers.newTieredPolicyBreachLedger(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String normalizeTieredPolicyBreachLedger(TieredPolicyBreachLedger item) {
        return PolicyBreachCyclePolicies.normalizePolicyBreachCycleCode(item.getCode());
    }
}
