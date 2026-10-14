package com.acme.finance.revrec.deferral.review;

import com.acme.finance.revrec.deferral.checkpoint.DeferralAgreement;
import com.acme.finance.revrec.deferral.checkpoint.DeferralAgreementPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DeferralReviewFromAgreementBridge {
    private DeferralReviewFromAgreementBridge() {}

    public static Map<String, Double> summarizeDeferralAgreementsForReview(List<DeferralAgreement> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DeferralAgreement item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<DeferralReview> deriveDeferralReviewsFromAgreement(List<DeferralAgreement> items) {
        List<DeferralReview> out = new ArrayList<>();
        for (DeferralAgreement item : items) {
            DeferralReview derived = DeferralReviews.newDeferralReview(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String scoreDeferralReview(DeferralReview item) {
        return DeferralAgreementPolicies.normalizeDeferralAgreementCode(item.getCode());
    }
}
