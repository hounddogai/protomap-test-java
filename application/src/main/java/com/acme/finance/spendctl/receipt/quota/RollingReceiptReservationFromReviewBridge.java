package com.acme.finance.spendctl.receipt.quota;

import com.acme.finance.spendctl.receipt.preference.ReceiptPreferencePolicies;
import com.acme.finance.spendctl.receipt.preference.ReceiptReview;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RollingReceiptReservationFromReviewBridge {
    private RollingReceiptReservationFromReviewBridge() {}

    public static Map<String, Double> summarizeReceiptReviewsForReservation(List<ReceiptReview> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ReceiptReview item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<RollingReceiptReservation> deriveRollingReceiptReservationsFromReview(List<ReceiptReview> items) {
        List<RollingReceiptReservation> out = new ArrayList<>();
        for (ReceiptReview item : items) {
            RollingReceiptReservation derived = RollingReceiptReservations.newRollingReceiptReservation(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String planRollingReceiptReservation(RollingReceiptReservation item) {
        return ReceiptPreferencePolicies.receiptPreferenceBucket(item.measuredValue());
    }
}
