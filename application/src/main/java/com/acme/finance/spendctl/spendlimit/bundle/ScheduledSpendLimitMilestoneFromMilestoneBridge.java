package com.acme.finance.spendctl.spendlimit.bundle;

import com.acme.finance.spendctl.vendorspend.spendmilestone.DefaultVendorSpendGroupPolicies;
import com.acme.finance.spendctl.vendorspend.spendmilestone.RegionalVendorSpendMilestone;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduledSpendLimitMilestoneFromMilestoneBridge {
    private ScheduledSpendLimitMilestoneFromMilestoneBridge() {}

    public static Map<String, Double> summarizeRegionalVendorSpendMilestonesForMilestone(List<RegionalVendorSpendMilestone> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RegionalVendorSpendMilestone item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduledSpendLimitMilestone> deriveScheduledSpendLimitMilestonesFromMilestone(List<RegionalVendorSpendMilestone> items) {
        List<ScheduledSpendLimitMilestone> out = new ArrayList<>();
        for (RegionalVendorSpendMilestone item : items) {
            ScheduledSpendLimitMilestone derived = ScheduledSpendLimitMilestones.newScheduledSpendLimitMilestone(
                    item.getCode() + "-next",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static String classifyScheduledSpendLimitMilestone(ScheduledSpendLimitMilestone item) {
        return DefaultVendorSpendGroupPolicies.defaultVendorSpendGroupBucket(item.projectedTotal());
    }
}
