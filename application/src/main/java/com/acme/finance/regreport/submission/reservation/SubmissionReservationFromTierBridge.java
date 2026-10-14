package com.acme.finance.regreport.submission.reservation;

import com.acme.finance.regreport.filing.quota.FilingTier;
import com.acme.finance.regreport.filing.quota.FilingTierPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SubmissionReservationFromTierBridge {
    private SubmissionReservationFromTierBridge() {}

    public static Map<String, Double> summarizeFilingTiersForReservation(List<FilingTier> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FilingTier item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<SubmissionReservation> deriveSubmissionReservationsFromTier(List<FilingTier> items) {
        List<SubmissionReservation> out = new ArrayList<>();
        for (FilingTier item : items) {
            SubmissionReservation derived = SubmissionReservations.newSubmissionReservation(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String balanceSubmissionReservation(SubmissionReservation item) {
        return FilingTierPolicies.filingTierBucket(item.measuredValue());
    }
}
