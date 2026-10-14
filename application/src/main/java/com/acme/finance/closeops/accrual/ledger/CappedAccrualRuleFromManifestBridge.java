package com.acme.finance.closeops.accrual.ledger;

import com.acme.finance.closeops.accrual.milestone.TieredAccrualManifest;
import com.acme.finance.closeops.accrual.milestone.TieredAccrualManifestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CappedAccrualRuleFromManifestBridge {
    private CappedAccrualRuleFromManifestBridge() {}

    public static Map<String, Double> summarizeTieredAccrualManifestsForRule(List<TieredAccrualManifest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TieredAccrualManifest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<CappedAccrualRule> deriveCappedAccrualRulesFromManifest(List<TieredAccrualManifest> items) {
        List<CappedAccrualRule> out = new ArrayList<>();
        for (TieredAccrualManifest item : items) {
            CappedAccrualRule derived = CappedAccrualRules.newCappedAccrualRule(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String assignCappedAccrualRule(CappedAccrualRule item) {
        return TieredAccrualManifestPolicies.normalizeTieredAccrualManifestCode(item.getCode());
    }
}
