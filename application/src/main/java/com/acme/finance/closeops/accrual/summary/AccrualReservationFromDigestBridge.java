package com.acme.finance.closeops.accrual.summary;

import com.acme.finance.closeops.accrual.estimate.AccrualDigest;
import com.acme.finance.closeops.accrual.estimate.AccrualSegmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AccrualReservationFromDigestBridge {
    private AccrualReservationFromDigestBridge() {}

    public static Map<String, Double> summarizeAccrualDigestsForReservation(List<AccrualDigest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AccrualDigest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<AccrualReservation> deriveAccrualReservationsFromDigest(List<AccrualDigest> items) {
        List<AccrualReservation> out = new ArrayList<>();
        for (AccrualDigest item : items) {
            AccrualReservation derived = AccrualReservations.newAccrualReservation(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String classifyAccrualReservation(AccrualReservation item) {
        return AccrualSegmentPolicies.accrualSegmentBucket(item.weightedLoad());
    }
}
