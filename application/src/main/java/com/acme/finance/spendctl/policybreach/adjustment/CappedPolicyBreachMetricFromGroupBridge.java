package com.acme.finance.spendctl.policybreach.adjustment;

import com.acme.finance.spendctl.spendlimit.proposal.GlobalSpendLimitGroup;
import com.acme.finance.spendctl.spendlimit.proposal.SpendLimitLedgerPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CappedPolicyBreachMetricFromGroupBridge {
    private CappedPolicyBreachMetricFromGroupBridge() {}

    public static Map<String, Double> summarizeGlobalSpendLimitGroupsForMetric(List<GlobalSpendLimitGroup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (GlobalSpendLimitGroup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<CappedPolicyBreachMetric> deriveCappedPolicyBreachMetricsFromGroup(List<GlobalSpendLimitGroup> items) {
        List<CappedPolicyBreachMetric> out = new ArrayList<>();
        for (GlobalSpendLimitGroup item : items) {
            CappedPolicyBreachMetric derived = CappedPolicyBreachMetrics.newCappedPolicyBreachMetric(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String computeCappedPolicyBreachMetric(CappedPolicyBreachMetric item) {
        return SpendLimitLedgerPolicies.spendLimitLedgerBucket(item.weightedTotal());
    }
}
