package com.acme.finance.leasing.rightofuse.userollup;

import com.acme.finance.leasing.lease.baseline.GlobalLeaseMilestonePolicies;
import com.acme.finance.leasing.lease.baseline.LeaseBaseline;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RightOfUsePolicyFromBaselineBridge {
    private RightOfUsePolicyFromBaselineBridge() {}

    public static Map<String, Double> summarizeLeaseBaselinesForPolicy(List<LeaseBaseline> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LeaseBaseline item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<RightOfUsePolicy> deriveRightOfUsePoliciesFromBaseline(List<LeaseBaseline> items) {
        List<RightOfUsePolicy> out = new ArrayList<>();
        for (LeaseBaseline item : items) {
            RightOfUsePolicy derived = RightOfUsePolicies.newRightOfUsePolicy(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String normalizeRightOfUsePolicy(RightOfUsePolicy item) {
        return GlobalLeaseMilestonePolicies.normalizeGlobalLeaseMilestoneCode(item.getCode());
    }
}
