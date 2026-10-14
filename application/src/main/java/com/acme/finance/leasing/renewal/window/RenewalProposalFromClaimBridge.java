package com.acme.finance.leasing.renewal.window;

import com.acme.finance.leasing.paymentschedule.target.PaymentScheduleClaim;
import com.acme.finance.leasing.paymentschedule.target.PaymentScheduleClaimPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RenewalProposalFromClaimBridge {
    private RenewalProposalFromClaimBridge() {}

    public static Map<String, Double> summarizePaymentScheduleClaimsForProposal(List<PaymentScheduleClaim> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PaymentScheduleClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netLoad(), Double::sum);
        }
        return totals;
    }

    public static List<RenewalProposal> deriveRenewalProposalsFromClaim(List<PaymentScheduleClaim> items) {
        List<RenewalProposal> out = new ArrayList<>();
        for (PaymentScheduleClaim item : items) {
            RenewalProposal derived = RenewalProposals.newRenewalProposal(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileRenewalProposal(RenewalProposal item) {
        return PaymentScheduleClaimPolicies.normalizePaymentScheduleClaimCode(item.getCode());
    }
}
