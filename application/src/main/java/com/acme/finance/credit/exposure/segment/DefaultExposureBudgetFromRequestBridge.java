package com.acme.finance.credit.exposure.segment;

import com.acme.finance.credit.rating.agreement.PendingRatingRequest;
import com.acme.finance.credit.rating.agreement.PendingRatingRequestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DefaultExposureBudgetFromRequestBridge {
    private DefaultExposureBudgetFromRequestBridge() {}

    public static Map<String, Double> summarizePendingRatingRequestsForBudget(List<PendingRatingRequest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingRatingRequest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<DefaultExposureBudget> deriveDefaultExposureBudgetsFromRequest(List<PendingRatingRequest> items) {
        List<DefaultExposureBudget> out = new ArrayList<>();
        for (PendingRatingRequest item : items) {
            DefaultExposureBudget derived = DefaultExposureBudgets.newDefaultExposureBudget(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String classifyDefaultExposureBudgetExtra(DefaultExposureBudget item) {
        return PendingRatingRequestPolicies.pendingRatingRequestBucket(item.netVolume());
    }
}
