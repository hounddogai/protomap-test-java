package com.acme.finance.revrec.schedule.item;

import com.acme.finance.revrec.contract.profile.GlobalContractQuota;
import com.acme.finance.revrec.contract.profile.GlobalContractQuotaPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TieredScheduleMilestoneFromQuotaBridge {
    private TieredScheduleMilestoneFromQuotaBridge() {}

    public static Map<String, Double> summarizeGlobalContractQuotasForMilestone(List<GlobalContractQuota> items) {
        Map<String, Double> totals = new HashMap<>();
        for (GlobalContractQuota item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<TieredScheduleMilestone> deriveTieredScheduleMilestonesFromQuota(List<GlobalContractQuota> items) {
        List<TieredScheduleMilestone> out = new ArrayList<>();
        for (GlobalContractQuota item : items) {
            TieredScheduleMilestone derived = TieredScheduleMilestones.newTieredScheduleMilestone(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeTieredScheduleMilestone(TieredScheduleMilestone item) {
        return GlobalContractQuotaPolicies.normalizeGlobalContractQuotaCode(item.getCode());
    }
}
