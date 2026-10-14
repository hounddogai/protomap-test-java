package com.acme.finance.investor.nav.budget;

import com.acme.finance.investor.distribution.proposal.DistributionMilestone;
import com.acme.finance.investor.distribution.proposal.PendingDistributionRulePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class NavNoticeFromMilestoneBridge {
    private NavNoticeFromMilestoneBridge() {}

    public static Map<String, Double> summarizeDistributionMilestonesForNotice(List<DistributionMilestone> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DistributionMilestone item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<NavNotice> deriveNavNoticesFromMilestone(List<DistributionMilestone> items) {
        List<NavNotice> out = new ArrayList<>();
        for (DistributionMilestone item : items) {
            NavNotice derived = NavNotices.newNavNotice(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String allocateNavNotice(NavNotice item) {
        return PendingDistributionRulePolicies.normalizePendingDistributionRuleCode(item.getCode());
    }
}
