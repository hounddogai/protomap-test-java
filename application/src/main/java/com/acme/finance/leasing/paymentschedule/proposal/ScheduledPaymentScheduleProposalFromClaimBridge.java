package com.acme.finance.leasing.paymentschedule.proposal;

import com.acme.finance.leasing.remeasurement.claim.FallbackRemeasurementRollupPolicies;
import com.acme.finance.leasing.remeasurement.claim.LegacyRemeasurementClaim;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduledPaymentScheduleProposalFromClaimBridge {
    private ScheduledPaymentScheduleProposalFromClaimBridge() {}

    public static Map<String, Double> summarizeLegacyRemeasurementClaimsForProposal(List<LegacyRemeasurementClaim> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyRemeasurementClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduledPaymentScheduleProposal> deriveScheduledPaymentScheduleProposalsFromClaim(List<LegacyRemeasurementClaim> items) {
        List<ScheduledPaymentScheduleProposal> out = new ArrayList<>();
        for (LegacyRemeasurementClaim item : items) {
            ScheduledPaymentScheduleProposal derived = ScheduledPaymentScheduleProposals.newScheduledPaymentScheduleProposal(
                    item.getCode() + "-next",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String assignScheduledPaymentScheduleProposal(ScheduledPaymentScheduleProposal item) {
        return FallbackRemeasurementRollupPolicies.normalizeFallbackRemeasurementRollupCode(item.getCode());
    }
}
