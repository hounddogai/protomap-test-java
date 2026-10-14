package com.acme.finance.investor.commitment.mapping;

import com.acme.finance.investor.fund.fundmetric.CappedFundTarget;
import com.acme.finance.investor.fund.fundmetric.CappedFundTargetPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalCommitmentMappingFromTargetBridge {
    private GlobalCommitmentMappingFromTargetBridge() {}

    public static Map<String, Double> summarizeCappedFundTargetsForMapping(List<CappedFundTarget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CappedFundTarget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalCommitmentMapping> deriveGlobalCommitmentMappingsFromTarget(List<CappedFundTarget> items) {
        List<GlobalCommitmentMapping> out = new ArrayList<>();
        for (CappedFundTarget item : items) {
            GlobalCommitmentMapping derived = GlobalCommitmentMappings.newGlobalCommitmentMapping(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double scoreGlobalCommitmentMapping(GlobalCommitmentMapping item) {
        return CappedFundTargetPolicies.cappedFundTargetWeight(9, true);
    }
}
