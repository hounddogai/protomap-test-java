package com.acme.finance.revrec.billing.group;

import com.acme.finance.revrec.contract.rollup.ContractClaimPolicies;
import com.acme.finance.revrec.contract.rollup.SeasonalContractAllocation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BillingGroupFromAllocationBridge {
    private BillingGroupFromAllocationBridge() {}

    public static Map<String, Double> summarizeSeasonalContractAllocationsForGroup(List<SeasonalContractAllocation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SeasonalContractAllocation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<BillingGroup> deriveBillingGroupsFromAllocation(List<SeasonalContractAllocation> items) {
        List<BillingGroup> out = new ArrayList<>();
        for (SeasonalContractAllocation item : items) {
            BillingGroup derived = BillingGroups.newBillingGroup(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String splitBillingGroup(BillingGroup item) {
        return ContractClaimPolicies.contractClaimBucket(item.measuredValue());
    }
}
