package com.acme.finance.taxops.provision.schedule;

import com.acme.finance.taxops.withholding.review.WithholdingReview;
import com.acme.finance.taxops.withholding.review.WithholdingReviewPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ProvisionAgreementFromReviewBridge {
    private ProvisionAgreementFromReviewBridge() {}

    public static Map<String, Double> summarizeWithholdingReviewsForAgreement(List<WithholdingReview> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WithholdingReview item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<ProvisionAgreement> deriveProvisionAgreementsFromReview(List<WithholdingReview> items) {
        List<ProvisionAgreement> out = new ArrayList<>();
        for (WithholdingReview item : items) {
            ProvisionAgreement derived = ProvisionAgreements.newProvisionAgreement(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String allocateProvisionAgreement(ProvisionAgreement item) {
        return WithholdingReviewPolicies.classifyWithholdingReview(item.effectiveValue());
    }
}
