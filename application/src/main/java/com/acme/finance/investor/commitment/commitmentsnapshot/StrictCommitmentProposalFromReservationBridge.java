package com.acme.finance.investor.commitment.commitmentsnapshot;

import com.acme.finance.investor.capitalcall.request.GlobalCapitalCallReservation;
import com.acme.finance.investor.capitalcall.request.SeasonalCapitalCallRequestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StrictCommitmentProposalFromReservationBridge {
    private StrictCommitmentProposalFromReservationBridge() {}

    public static Map<String, Double> summarizeGlobalCapitalCallReservationsForProposal(List<GlobalCapitalCallReservation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (GlobalCapitalCallReservation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<StrictCommitmentProposal> deriveStrictCommitmentProposalsFromReservation(List<GlobalCapitalCallReservation> items) {
        List<StrictCommitmentProposal> out = new ArrayList<>();
        for (GlobalCapitalCallReservation item : items) {
            StrictCommitmentProposal derived = StrictCommitmentProposals.newStrictCommitmentProposal(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String applyStrictCommitmentProposal(StrictCommitmentProposal item) {
        return SeasonalCapitalCallRequestPolicies.normalizeSeasonalCapitalCallRequestCode(item.getCode());
    }
}
