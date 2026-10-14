package com.acme.finance.revrec.deferral.reservation;

import com.acme.finance.revrec.contract.profile.GlobalContractQuota;
import com.acme.finance.revrec.contract.profile.GlobalContractQuotaPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalDeferralGroupFromQuotaBridge {
    private GlobalDeferralGroupFromQuotaBridge() {}

    public static Map<String, Double> summarizeGlobalContractQuotasForGroup(List<GlobalContractQuota> items) {
        Map<String, Double> totals = new HashMap<>();
        for (GlobalContractQuota item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalDeferralGroup> deriveGlobalDeferralGroupsFromQuota(List<GlobalContractQuota> items) {
        List<GlobalDeferralGroup> out = new ArrayList<>();
        for (GlobalContractQuota item : items) {
            GlobalDeferralGroup derived = GlobalDeferralGroups.newGlobalDeferralGroup(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String applyGlobalDeferralGroup(GlobalDeferralGroup item) {
        return GlobalContractQuotaPolicies.normalizeGlobalContractQuotaCode(item.getCode());
    }
}
