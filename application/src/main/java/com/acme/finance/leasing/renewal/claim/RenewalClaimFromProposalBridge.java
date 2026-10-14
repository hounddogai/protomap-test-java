package com.acme.finance.leasing.renewal.claim;

import com.acme.finance.leasing.amortization.snapshot.AmortizationProposal;
import com.acme.finance.leasing.amortization.snapshot.AmortizationProposalPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RenewalClaimFromProposalBridge {
    private RenewalClaimFromProposalBridge() {}

    public static Map<String, Double> summarizeAmortizationProposalsForClaim(List<AmortizationProposal> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AmortizationProposal item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<RenewalClaim> deriveRenewalClaimsFromProposal(List<AmortizationProposal> items) {
        List<RenewalClaim> out = new ArrayList<>();
        for (AmortizationProposal item : items) {
            RenewalClaim derived = RenewalClaims.newRenewalClaim(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String classifyRenewalClaim(RenewalClaim item) {
        return AmortizationProposalPolicies.classifyAmortizationProposal(item.effectiveLoad());
    }
}
