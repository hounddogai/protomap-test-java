package com.acme.finance.investor.commitment.reservation;

import com.acme.finance.investor.fund.fundreservation.RegionalFundReservation;
import com.acme.finance.investor.fund.fundreservation.RegionalFundReservationPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalCommitmentProposalFromReservationBridge {
    private GlobalCommitmentProposalFromReservationBridge() {}

    public static Map<String, Double> summarizeRegionalFundReservationsForProposal(List<RegionalFundReservation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RegionalFundReservation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalCommitmentProposal> deriveGlobalCommitmentProposalsFromReservation(List<RegionalFundReservation> items) {
        List<GlobalCommitmentProposal> out = new ArrayList<>();
        for (RegionalFundReservation item : items) {
            GlobalCommitmentProposal derived = GlobalCommitmentProposals.newGlobalCommitmentProposal(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double balanceGlobalCommitmentProposal(GlobalCommitmentProposal item) {
        return RegionalFundReservationPolicies.regionalFundReservationWeight(7, true);
    }
}
