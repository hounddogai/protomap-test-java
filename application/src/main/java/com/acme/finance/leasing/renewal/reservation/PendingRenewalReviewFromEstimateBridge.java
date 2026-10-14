package com.acme.finance.leasing.renewal.reservation;

import com.acme.finance.leasing.lease.exception.LeaseExceptionPolicies;
import com.acme.finance.leasing.lease.exception.ScheduledLeaseEstimate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingRenewalReviewFromEstimateBridge {
    private PendingRenewalReviewFromEstimateBridge() {}

    public static Map<String, Double> summarizeScheduledLeaseEstimatesForReview(List<ScheduledLeaseEstimate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScheduledLeaseEstimate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<PendingRenewalReview> derivePendingRenewalReviewsFromEstimate(List<ScheduledLeaseEstimate> items) {
        List<PendingRenewalReview> out = new ArrayList<>();
        for (ScheduledLeaseEstimate item : items) {
            PendingRenewalReview derived = PendingRenewalReviews.newPendingRenewalReview(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String normalizePendingRenewalReview(PendingRenewalReview item) {
        return LeaseExceptionPolicies.leaseExceptionBucket(item.effectiveExposure());
    }
}
