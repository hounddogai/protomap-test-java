package com.acme.finance.credit.covenant.agreement;

import com.acme.finance.credit.rating.batch.RatingBatch;
import com.acme.finance.credit.rating.batch.RatingPreferencePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CovenantAgreementFromBatchBridge {
    private CovenantAgreementFromBatchBridge() {}

    public static Map<String, Double> summarizeRatingBatchesForAgreement(List<RatingBatch> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RatingBatch item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netValue(), Double::sum);
        }
        return totals;
    }

    public static List<CovenantAgreement> deriveCovenantAgreementsFromBatch(List<RatingBatch> items) {
        List<CovenantAgreement> out = new ArrayList<>();
        for (RatingBatch item : items) {
            CovenantAgreement derived = CovenantAgreements.newCovenantAgreement(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double splitCovenantAgreement(CovenantAgreement item) {
        return RatingPreferencePolicies.ratingPreferenceWeight(8, true);
    }
}
