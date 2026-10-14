package com.acme.finance.cashmgmt.cashposition.agreement;

import com.acme.finance.cashmgmt.sweep.allocation.CappedSweepBundle;
import com.acme.finance.cashmgmt.sweep.allocation.SweepAllocationPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CashPositionReservationFromBundleBridge {
    private CashPositionReservationFromBundleBridge() {}

    public static Map<String, Double> summarizeCappedSweepBundlesForReservation(List<CappedSweepBundle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CappedSweepBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<CashPositionReservation> deriveCashPositionReservationsFromBundle(List<CappedSweepBundle> items) {
        List<CashPositionReservation> out = new ArrayList<>();
        for (CappedSweepBundle item : items) {
            CashPositionReservation derived = CashPositionReservations.newCashPositionReservation(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String deriveCashPositionReservation(CashPositionReservation item) {
        return SweepAllocationPolicies.sweepAllocationBucket(item.weightedTotal());
    }
}
