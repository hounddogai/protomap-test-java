package com.acme.finance.regreport.submission.request;

import com.acme.finance.regreport.statutoryreturn.assignment.StatutoryReturnAssignmentPolicies;
import com.acme.finance.regreport.statutoryreturn.assignment.StatutoryReturnReservation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SubmissionRequestFromReservationBridge {
    private SubmissionRequestFromReservationBridge() {}

    public static Map<String, Double> summarizeStatutoryReturnReservationsForRequest(List<StatutoryReturnReservation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StatutoryReturnReservation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<SubmissionRequest> deriveSubmissionRequestsFromReservation(List<StatutoryReturnReservation> items) {
        List<SubmissionRequest> out = new ArrayList<>();
        for (StatutoryReturnReservation item : items) {
            SubmissionRequest derived = SubmissionRequests.newSubmissionRequest(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double scoreSubmissionRequest(SubmissionRequest item) {
        return StatutoryReturnAssignmentPolicies.statutoryReturnAssignmentWeight(3, true);
    }
}
