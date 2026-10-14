package com.acme.finance.spendctl.vendorspend.spendvariance;

import com.acme.finance.spendctl.purchasecard.cardscore.BatchedPurchaseCardAssignment;
import com.acme.finance.spendctl.purchasecard.cardscore.BatchedPurchaseCardAssignmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DefaultVendorSpendPlanFromAssignmentBridge {
    private DefaultVendorSpendPlanFromAssignmentBridge() {}

    public static Map<String, Double> summarizeBatchedPurchaseCardAssignmentsForPlan(List<BatchedPurchaseCardAssignment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BatchedPurchaseCardAssignment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<DefaultVendorSpendPlan> deriveDefaultVendorSpendPlansFromAssignment(List<BatchedPurchaseCardAssignment> items) {
        List<DefaultVendorSpendPlan> out = new ArrayList<>();
        for (BatchedPurchaseCardAssignment item : items) {
            DefaultVendorSpendPlan derived = DefaultVendorSpendPlans.newDefaultVendorSpendPlan(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double resolveDefaultVendorSpendPlan(DefaultVendorSpendPlan item) {
        return BatchedPurchaseCardAssignmentPolicies.batchedPurchaseCardAssignmentWeight(8, true);
    }
}
