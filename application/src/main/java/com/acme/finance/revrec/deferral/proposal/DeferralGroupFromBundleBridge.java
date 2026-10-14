package com.acme.finance.revrec.deferral.proposal;

import com.acme.finance.revrec.contract.recorditem.ContractAllocationPolicies;
import com.acme.finance.revrec.contract.recorditem.ContractBundle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DeferralGroupFromBundleBridge {
    private DeferralGroupFromBundleBridge() {}

    public static Map<String, Double> summarizeContractBundlesForGroup(List<ContractBundle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ContractBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<DeferralGroup> deriveDeferralGroupsFromBundle(List<ContractBundle> items) {
        List<DeferralGroup> out = new ArrayList<>();
        for (ContractBundle item : items) {
            DeferralGroup derived = DeferralGroups.newDeferralGroup(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double splitDeferralGroup(DeferralGroup item) {
        return ContractAllocationPolicies.contractAllocationWeight(1, true);
    }
}
