package com.acme.finance.fpna.allocation.policy;

import com.acme.finance.fpna.headcountplan.planledger.HeadcountPlanPolicy;
import com.acme.finance.fpna.headcountplan.planledger.ScheduledHeadcountPlanOverridePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StrictAllocationNoticeFromPolicyBridge {
    private StrictAllocationNoticeFromPolicyBridge() {}

    public static Map<String, Double> summarizeHeadcountPlanPoliciesForNotice(List<HeadcountPlanPolicy> items) {
        Map<String, Double> totals = new HashMap<>();
        for (HeadcountPlanPolicy item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveExposure(), Double::sum);
        }
        return totals;
    }

    public static List<StrictAllocationNotice> deriveStrictAllocationNoticesFromPolicy(List<HeadcountPlanPolicy> items) {
        List<StrictAllocationNotice> out = new ArrayList<>();
        for (HeadcountPlanPolicy item : items) {
            StrictAllocationNotice derived = StrictAllocationNotices.newStrictAllocationNotice(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeStrictAllocationNotice(StrictAllocationNotice item) {
        return ScheduledHeadcountPlanOverridePolicies.scheduledHeadcountPlanOverrideBucket(item.netLoad());
    }
}
