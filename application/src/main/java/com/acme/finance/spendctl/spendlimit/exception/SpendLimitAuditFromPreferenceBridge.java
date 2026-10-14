package com.acme.finance.spendctl.spendlimit.exception;

import com.acme.finance.spendctl.spendlimit.limitpreference.DefaultSpendLimitPreference;
import com.acme.finance.spendctl.spendlimit.limitpreference.SpendLimitThresholdPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SpendLimitAuditFromPreferenceBridge {
    private SpendLimitAuditFromPreferenceBridge() {}

    public static Map<String, Double> summarizeDefaultSpendLimitPreferencesForAudit(List<DefaultSpendLimitPreference> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DefaultSpendLimitPreference item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<SpendLimitAudit> deriveSpendLimitAuditsFromPreference(List<DefaultSpendLimitPreference> items) {
        List<SpendLimitAudit> out = new ArrayList<>();
        for (DefaultSpendLimitPreference item : items) {
            SpendLimitAudit derived = SpendLimitAudits.newSpendLimitAudit(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String rankSpendLimitAudit(SpendLimitAudit item) {
        return SpendLimitThresholdPolicies.spendLimitThresholdBucket(item.effectiveTotal());
    }
}
