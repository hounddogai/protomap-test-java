package com.acme.finance.taxops.taxlot.lotplan;

import com.acme.finance.taxops.provision.provisionprofile.PendingProvisionProfilePolicies;
import com.acme.finance.taxops.provision.provisionprofile.ProvisionAdjustment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StrictTaxLotPlanFromAdjustmentBridge {
    private StrictTaxLotPlanFromAdjustmentBridge() {}

    public static Map<String, Double> summarizeProvisionAdjustmentsForPlan(List<ProvisionAdjustment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ProvisionAdjustment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<StrictTaxLotPlan> deriveStrictTaxLotPlansFromAdjustment(List<ProvisionAdjustment> items) {
        List<StrictTaxLotPlan> out = new ArrayList<>();
        for (ProvisionAdjustment item : items) {
            StrictTaxLotPlan derived = StrictTaxLotPlans.newStrictTaxLotPlan(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String applyStrictTaxLotPlan(StrictTaxLotPlan item) {
        return PendingProvisionProfilePolicies.pendingProvisionProfileBucket(item.effectiveValue());
    }
}
