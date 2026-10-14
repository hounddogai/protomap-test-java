package com.acme.finance.spendctl.policybreach.batch;

import com.acme.finance.spendctl.vendorspend.plan.PrimaryVendorSpendMilestone;
import com.acme.finance.spendctl.vendorspend.plan.VendorSpendPlanPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PolicyBreachBatchFromMilestoneBridge {
    private PolicyBreachBatchFromMilestoneBridge() {}

    public static Map<String, Double> summarizePrimaryVendorSpendMilestonesForBatch(List<PrimaryVendorSpendMilestone> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PrimaryVendorSpendMilestone item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<PolicyBreachBatch> derivePolicyBreachBatchesFromMilestone(List<PrimaryVendorSpendMilestone> items) {
        List<PolicyBreachBatch> out = new ArrayList<>();
        for (PrimaryVendorSpendMilestone item : items) {
            PolicyBreachBatch derived = PolicyBreachBatches.newPolicyBreachBatch(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double allocatePolicyBreachBatch(PolicyBreachBatch item) {
        return VendorSpendPlanPolicies.vendorSpendPlanWeight(9, true);
    }
}
