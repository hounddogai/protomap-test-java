package com.acme.finance.leasing.lease.leaserollup;

import com.acme.finance.leasing.amortization.cycle.AmortizationReservationPolicies;
import com.acme.finance.leasing.amortization.cycle.CappedAmortizationReservation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TieredLeaseRollupFromReservationBridge {
    private TieredLeaseRollupFromReservationBridge() {}

    public static Map<String, Double> summarizeCappedAmortizationReservationsForRollup(List<CappedAmortizationReservation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CappedAmortizationReservation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<TieredLeaseRollup> deriveTieredLeaseRollupsFromReservation(List<CappedAmortizationReservation> items) {
        List<TieredLeaseRollup> out = new ArrayList<>();
        for (CappedAmortizationReservation item : items) {
            TieredLeaseRollup derived = TieredLeaseRollups.newTieredLeaseRollup(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String normalizeTieredLeaseRollup(TieredLeaseRollup item) {
        return AmortizationReservationPolicies.normalizeAmortizationReservationCode(item.getCode());
    }
}
