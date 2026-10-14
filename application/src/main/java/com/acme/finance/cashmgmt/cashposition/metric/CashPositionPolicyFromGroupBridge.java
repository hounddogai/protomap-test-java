package com.acme.finance.cashmgmt.cashposition.metric;

import com.acme.finance.cashmgmt.pool.allocation.PoolAllocationPolicies;
import com.acme.finance.cashmgmt.pool.allocation.PoolGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CashPositionPolicyFromGroupBridge {
    private CashPositionPolicyFromGroupBridge() {}

    public static Map<String, Double> summarizePoolGroupsForPolicy(List<PoolGroup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PoolGroup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<CashPositionPolicy> deriveCashPositionPoliciesFromGroup(List<PoolGroup> items) {
        List<CashPositionPolicy> out = new ArrayList<>();
        for (PoolGroup item : items) {
            CashPositionPolicy derived = CashPositionPolicies.newCashPositionPolicy(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String rankCashPositionPolicy(CashPositionPolicy item) {
        return PoolAllocationPolicies.classifyPoolAllocation(item.adjustedExposure());
    }
}
