package com.acme.finance.investor.nav.claim;

import com.acme.finance.investor.allocation.assignment.AllocationBundlePolicies;
import com.acme.finance.investor.allocation.assignment.AllocationReservation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TieredNavProposalFromReservationBridge {
    private TieredNavProposalFromReservationBridge() {}

    public static Map<String, Double> summarizeAllocationReservationsForProposal(List<AllocationReservation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AllocationReservation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<TieredNavProposal> deriveTieredNavProposalsFromReservation(List<AllocationReservation> items) {
        List<TieredNavProposal> out = new ArrayList<>();
        for (AllocationReservation item : items) {
            TieredNavProposal derived = TieredNavProposals.newTieredNavProposal(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String estimateTieredNavProposal(TieredNavProposal item) {
        return AllocationBundlePolicies.allocationBundleBucket(item.projectedTotal());
    }
}
