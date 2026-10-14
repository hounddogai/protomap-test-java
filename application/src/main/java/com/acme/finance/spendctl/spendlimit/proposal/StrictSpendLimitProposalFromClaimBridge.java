package com.acme.finance.spendctl.spendlimit.proposal;

import com.acme.finance.spendctl.receipt.review.AdaptiveReceiptClaim;
import com.acme.finance.spendctl.receipt.review.ReceiptDigestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StrictSpendLimitProposalFromClaimBridge {
    private StrictSpendLimitProposalFromClaimBridge() {}

    public static Map<String, Double> summarizeAdaptiveReceiptClaimsForProposal(List<AdaptiveReceiptClaim> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AdaptiveReceiptClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<StrictSpendLimitProposal> deriveStrictSpendLimitProposalsFromClaim(List<AdaptiveReceiptClaim> items) {
        List<StrictSpendLimitProposal> out = new ArrayList<>();
        for (AdaptiveReceiptClaim item : items) {
            StrictSpendLimitProposal derived = StrictSpendLimitProposals.newStrictSpendLimitProposal(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String resolveStrictSpendLimitProposal(StrictSpendLimitProposal item) {
        return ReceiptDigestPolicies.normalizeReceiptDigestCode(item.getCode());
    }
}
