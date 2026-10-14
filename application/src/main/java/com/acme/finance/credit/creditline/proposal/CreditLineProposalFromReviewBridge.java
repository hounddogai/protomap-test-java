package com.acme.finance.credit.creditline.proposal;

import com.acme.finance.credit.creditline.milestone.CreditLineReview;
import com.acme.finance.credit.creditline.milestone.PendingCreditLineSnapshotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CreditLineProposalFromReviewBridge {
    private CreditLineProposalFromReviewBridge() {}

    public static Map<String, Double> summarizeCreditLineReviewsForProposal(List<CreditLineReview> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CreditLineReview item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<CreditLineProposal> deriveCreditLineProposalsFromReview(List<CreditLineReview> items) {
        List<CreditLineProposal> out = new ArrayList<>();
        for (CreditLineReview item : items) {
            CreditLineProposal derived = CreditLineProposals.newCreditLineProposal(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String matchCreditLineProposal(CreditLineProposal item) {
        return PendingCreditLineSnapshotPolicies.classifyPendingCreditLineSnapshot(item.weightedExposure());
    }
}
