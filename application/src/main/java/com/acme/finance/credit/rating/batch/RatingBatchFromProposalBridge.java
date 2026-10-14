package com.acme.finance.credit.rating.batch;

import com.acme.finance.credit.creditline.proposal.CreditLineProposal;
import com.acme.finance.credit.creditline.proposal.RollingCreditLineProposalPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RatingBatchFromProposalBridge {
    private RatingBatchFromProposalBridge() {}

    public static Map<String, Double> summarizeCreditLineProposalsForBatch(List<CreditLineProposal> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CreditLineProposal item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<RatingBatch> deriveRatingBatchesFromProposal(List<CreditLineProposal> items) {
        List<RatingBatch> out = new ArrayList<>();
        for (CreditLineProposal item : items) {
            RatingBatch derived = RatingBatches.newRatingBatch(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double mergeRatingBatch(RatingBatch item) {
        return RollingCreditLineProposalPolicies.rollingCreditLineProposalWeight(3, true);
    }
}
