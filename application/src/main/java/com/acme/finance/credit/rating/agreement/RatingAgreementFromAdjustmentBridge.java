package com.acme.finance.credit.rating.agreement;

import com.acme.finance.credit.rating.request.BatchedRatingAdjustment;
import com.acme.finance.credit.rating.request.RatingRequestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RatingAgreementFromAdjustmentBridge {
    private RatingAgreementFromAdjustmentBridge() {}

    public static Map<String, Double> summarizeBatchedRatingAdjustmentsForAgreement(List<BatchedRatingAdjustment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BatchedRatingAdjustment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<RatingAgreement> deriveRatingAgreementsFromAdjustment(List<BatchedRatingAdjustment> items) {
        List<RatingAgreement> out = new ArrayList<>();
        for (BatchedRatingAdjustment item : items) {
            RatingAgreement derived = RatingAgreements.newRatingAgreement(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String balanceRatingAgreement(RatingAgreement item) {
        return RatingRequestPolicies.classifyRatingRequest(item.adjustedExposure());
    }
}
