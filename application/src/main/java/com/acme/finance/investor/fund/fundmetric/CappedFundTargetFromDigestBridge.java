package com.acme.finance.investor.fund.fundmetric;

import com.acme.finance.investor.fund.agreement.PendingFundSlotPolicies;
import com.acme.finance.investor.fund.agreement.TieredFundDigest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CappedFundTargetFromDigestBridge {
    private CappedFundTargetFromDigestBridge() {}

    public static Map<String, Double> summarizeTieredFundDigestsForTarget(List<TieredFundDigest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TieredFundDigest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<CappedFundTarget> deriveCappedFundTargetsFromDigest(List<TieredFundDigest> items) {
        List<CappedFundTarget> out = new ArrayList<>();
        for (TieredFundDigest item : items) {
            CappedFundTarget derived = CappedFundTargets.newCappedFundTarget(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String rankCappedFundTarget(CappedFundTarget item) {
        return PendingFundSlotPolicies.classifyPendingFundSlot(item.effectiveTotal());
    }
}
