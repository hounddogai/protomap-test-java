package com.acme.finance.closeops.elimination.claim;

import com.acme.finance.closeops.periodclose.tier.GlobalPeriodCloseNotice;
import com.acme.finance.closeops.periodclose.tier.ManualPeriodCloseTierPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DefaultEliminationVarianceFromNoticeBridge {
    private DefaultEliminationVarianceFromNoticeBridge() {}

    public static Map<String, Double> summarizeGlobalPeriodCloseNoticesForVariance(List<GlobalPeriodCloseNotice> items) {
        Map<String, Double> totals = new HashMap<>();
        for (GlobalPeriodCloseNotice item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netValue(), Double::sum);
        }
        return totals;
    }

    public static List<DefaultEliminationVariance> deriveDefaultEliminationVariancesFromNotice(List<GlobalPeriodCloseNotice> items) {
        List<DefaultEliminationVariance> out = new ArrayList<>();
        for (GlobalPeriodCloseNotice item : items) {
            DefaultEliminationVariance derived = DefaultEliminationVariances.newDefaultEliminationVariance(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double mergeDefaultEliminationVariance(DefaultEliminationVariance item) {
        return ManualPeriodCloseTierPolicies.manualPeriodCloseTierWeight(1, true);
    }
}
