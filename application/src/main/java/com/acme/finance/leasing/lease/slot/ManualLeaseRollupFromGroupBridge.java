package com.acme.finance.leasing.lease.slot;

import com.acme.finance.leasing.renewal.group.RegionalRenewalNoticePolicies;
import com.acme.finance.leasing.renewal.group.TieredRenewalGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualLeaseRollupFromGroupBridge {
    private ManualLeaseRollupFromGroupBridge() {}

    public static Map<String, Double> summarizeTieredRenewalGroupsForRollup(List<TieredRenewalGroup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TieredRenewalGroup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<ManualLeaseRollup> deriveManualLeaseRollupsFromGroup(List<TieredRenewalGroup> items) {
        List<ManualLeaseRollup> out = new ArrayList<>();
        for (TieredRenewalGroup item : items) {
            ManualLeaseRollup derived = ManualLeaseRollups.newManualLeaseRollup(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String allocateManualLeaseRollup(ManualLeaseRollup item) {
        return RegionalRenewalNoticePolicies.classifyRegionalRenewalNotice(item.netExposure());
    }
}
