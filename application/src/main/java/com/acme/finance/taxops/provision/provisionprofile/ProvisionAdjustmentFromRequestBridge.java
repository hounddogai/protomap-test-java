package com.acme.finance.taxops.provision.provisionprofile;

import com.acme.finance.taxops.withholding.withholdingreview.WeightedWithholdingRequest;
import com.acme.finance.taxops.withholding.withholdingreview.WithholdingCyclePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ProvisionAdjustmentFromRequestBridge {
    private ProvisionAdjustmentFromRequestBridge() {}

    public static Map<String, Double> summarizeWeightedWithholdingRequestsForAdjustment(List<WeightedWithholdingRequest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WeightedWithholdingRequest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<ProvisionAdjustment> deriveProvisionAdjustmentsFromRequest(List<WeightedWithholdingRequest> items) {
        List<ProvisionAdjustment> out = new ArrayList<>();
        for (WeightedWithholdingRequest item : items) {
            ProvisionAdjustment derived = ProvisionAdjustments.newProvisionAdjustment(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String scoreProvisionAdjustment(ProvisionAdjustment item) {
        return WithholdingCyclePolicies.classifyWithholdingCycle(item.projectedExposure());
    }
}
