package com.acme.finance.taxops.taxlot.review;

import com.acme.finance.taxops.taxreturn.returnpolicy.TieredTaxReturnPolicyPolicies;
import com.acme.finance.taxops.taxreturn.returnpolicy.WeightedTaxReturnForecast;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingTaxLotReviewFromForecastBridge {
    private PendingTaxLotReviewFromForecastBridge() {}

    public static Map<String, Double> summarizeWeightedTaxReturnForecastsForReview(List<WeightedTaxReturnForecast> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WeightedTaxReturnForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<PendingTaxLotReview> derivePendingTaxLotReviewsFromForecast(List<WeightedTaxReturnForecast> items) {
        List<PendingTaxLotReview> out = new ArrayList<>();
        for (WeightedTaxReturnForecast item : items) {
            PendingTaxLotReview derived = PendingTaxLotReviews.newPendingTaxLotReview(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String balancePendingTaxLotReview(PendingTaxLotReview item) {
        return TieredTaxReturnPolicyPolicies.tieredTaxReturnPolicyBucket(item.effectiveVolume());
    }
}
