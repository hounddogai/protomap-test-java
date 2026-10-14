package com.acme.finance.revrec.billing.checkpoint;

import com.acme.finance.revrec.contract.forecast.ContractReservation;
import com.acme.finance.revrec.contract.forecast.ContractReservationPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BillingCheckpointFromReservationBridge {
    private BillingCheckpointFromReservationBridge() {}

    public static Map<String, Double> summarizeContractReservationsForCheckpoint(List<ContractReservation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ContractReservation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<BillingCheckpoint> deriveBillingCheckpointsFromReservation(List<ContractReservation> items) {
        List<BillingCheckpoint> out = new ArrayList<>();
        for (ContractReservation item : items) {
            BillingCheckpoint derived = BillingCheckpoints.newBillingCheckpoint(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double deriveBillingCheckpoint(BillingCheckpoint item) {
        return ContractReservationPolicies.contractReservationWeight(5, true);
    }
}
