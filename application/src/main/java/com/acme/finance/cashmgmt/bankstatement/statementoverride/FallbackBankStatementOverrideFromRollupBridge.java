package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import com.acme.finance.cashmgmt.bankstatement.variance.PendingBankStatementRollup;
import com.acme.finance.cashmgmt.bankstatement.variance.PendingBankStatementRollupPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackBankStatementOverrideFromRollupBridge {
    private FallbackBankStatementOverrideFromRollupBridge() {}

    public static Map<String, Double> summarizePendingBankStatementRollupsForOverride(List<PendingBankStatementRollup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingBankStatementRollup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackBankStatementOverride> deriveFallbackBankStatementOverridesFromRollup(List<PendingBankStatementRollup> items) {
        List<FallbackBankStatementOverride> out = new ArrayList<>();
        for (PendingBankStatementRollup item : items) {
            FallbackBankStatementOverride derived = FallbackBankStatementOverrides.newFallbackBankStatementOverride(
                    item.getCode() + "-plan",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String resolveFallbackBankStatementOverride(FallbackBankStatementOverride item) {
        return PendingBankStatementRollupPolicies.pendingBankStatementRollupBucket(item.measuredValue());
    }
}
