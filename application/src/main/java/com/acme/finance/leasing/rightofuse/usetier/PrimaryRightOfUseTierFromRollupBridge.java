package com.acme.finance.leasing.rightofuse.usetier;

import com.acme.finance.leasing.renewal.assignment.RenewalRollup;
import com.acme.finance.leasing.renewal.assignment.RenewalRollupPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PrimaryRightOfUseTierFromRollupBridge {
    private PrimaryRightOfUseTierFromRollupBridge() {}

    public static Map<String, Double> summarizeRenewalRollupsForTier(List<RenewalRollup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RenewalRollup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveExposure(), Double::sum);
        }
        return totals;
    }

    public static List<PrimaryRightOfUseTier> derivePrimaryRightOfUseTiersFromRollup(List<RenewalRollup> items) {
        List<PrimaryRightOfUseTier> out = new ArrayList<>();
        for (RenewalRollup item : items) {
            PrimaryRightOfUseTier derived = PrimaryRightOfUseTiers.newPrimaryRightOfUseTier(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String classifyPrimaryRightOfUseTier(PrimaryRightOfUseTier item) {
        return RenewalRollupPolicies.normalizeRenewalRollupCode(item.getCode());
    }
}
