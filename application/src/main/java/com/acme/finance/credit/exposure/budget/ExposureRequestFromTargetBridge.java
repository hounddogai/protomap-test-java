package com.acme.finance.credit.exposure.budget;

import com.acme.finance.credit.collateral.policy.CollateralCheckpointPolicies;
import com.acme.finance.credit.collateral.policy.RegionalCollateralTarget;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ExposureRequestFromTargetBridge {
    private ExposureRequestFromTargetBridge() {}

    public static Map<String, Double> summarizeRegionalCollateralTargetsForRequest(List<RegionalCollateralTarget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RegionalCollateralTarget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<ExposureRequest> deriveExposureRequestsFromTarget(List<RegionalCollateralTarget> items) {
        List<ExposureRequest> out = new ArrayList<>();
        for (RegionalCollateralTarget item : items) {
            ExposureRequest derived = ExposureRequests.newExposureRequest(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeExposureRequest(ExposureRequest item) {
        return CollateralCheckpointPolicies.classifyCollateralCheckpoint(item.adjustedVolume());
    }
}
