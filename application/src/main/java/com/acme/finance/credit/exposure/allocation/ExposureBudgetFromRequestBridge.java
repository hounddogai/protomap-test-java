package com.acme.finance.credit.exposure.allocation;

import com.acme.finance.credit.collateral.estimate.CollateralRequest;
import com.acme.finance.credit.collateral.estimate.CollateralRequestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ExposureBudgetFromRequestBridge {
    private ExposureBudgetFromRequestBridge() {}

    public static Map<String, Double> summarizeCollateralRequestsForBudget(List<CollateralRequest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CollateralRequest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<ExposureBudget> deriveExposureBudgetsFromRequest(List<CollateralRequest> items) {
        List<ExposureBudget> out = new ArrayList<>();
        for (CollateralRequest item : items) {
            ExposureBudget derived = ExposureBudgets.newExposureBudget(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String assignExposureBudget(ExposureBudget item) {
        return CollateralRequestPolicies.collateralRequestBucket(item.projectedTotal());
    }
}
