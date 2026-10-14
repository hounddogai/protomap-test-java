package com.acme.finance.leasing.lease.baseline;

import com.acme.finance.leasing.renewal.reservation.PendingRenewalReview;
import com.acme.finance.leasing.renewal.reservation.RenewalReservationPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalLeaseScheduleFromReviewBridge {
    private GlobalLeaseScheduleFromReviewBridge() {}

    public static Map<String, Double> summarizePendingRenewalReviewsForSchedule(List<PendingRenewalReview> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingRenewalReview item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveExposure(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalLeaseSchedule> deriveGlobalLeaseSchedulesFromReview(List<PendingRenewalReview> items) {
        List<GlobalLeaseSchedule> out = new ArrayList<>();
        for (PendingRenewalReview item : items) {
            GlobalLeaseSchedule derived = GlobalLeaseSchedules.newGlobalLeaseSchedule(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String rankGlobalLeaseSchedule(GlobalLeaseSchedule item) {
        return RenewalReservationPolicies.renewalReservationBucket(item.netLoad());
    }
}
