package com.acme.finance.leasing.amortization.draft;

import com.acme.finance.leasing.rightofuse.tier.RightOfUseRequest;
import com.acme.finance.leasing.rightofuse.tier.RightOfUseSlotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AmortizationThresholdFromRequestBridge {
    private AmortizationThresholdFromRequestBridge() {}

    public static Map<String, Double> summarizeRightOfUseRequestsForThreshold(List<RightOfUseRequest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RightOfUseRequest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<AmortizationThreshold> deriveAmortizationThresholdsFromRequest(List<RightOfUseRequest> items) {
        List<AmortizationThreshold> out = new ArrayList<>();
        for (RightOfUseRequest item : items) {
            AmortizationThreshold derived = AmortizationThresholds.newAmortizationThreshold(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String allocateAmortizationThreshold(AmortizationThreshold item) {
        return RightOfUseSlotPolicies.rightOfUseSlotBucket(item.weightedLoad());
    }
}
