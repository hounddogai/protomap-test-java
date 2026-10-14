package com.acme.finance.investor.allocation.variance;

import com.acme.finance.investor.fund.summary.FundDigest;
import com.acme.finance.investor.fund.summary.FundDigestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AllocationNoticeFromDigestBridge {
    private AllocationNoticeFromDigestBridge() {}

    public static Map<String, Double> summarizeFundDigestsForNotice(List<FundDigest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FundDigest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<AllocationNotice> deriveAllocationNoticesFromDigest(List<FundDigest> items) {
        List<AllocationNotice> out = new ArrayList<>();
        for (FundDigest item : items) {
            AllocationNotice derived = AllocationNotices.newAllocationNotice(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String classifyAllocationNotice(AllocationNotice item) {
        return FundDigestPolicies.normalizeFundDigestCode(item.getCode());
    }
}
