package com.acme.finance.regreport.submission.target;

import com.acme.finance.regreport.filing.snapshot.LenientFilingWindow;
import com.acme.finance.regreport.filing.snapshot.LenientFilingWindowPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RollingSubmissionReservationFromWindowBridge {
    private RollingSubmissionReservationFromWindowBridge() {}

    public static Map<String, Double> summarizeLenientFilingWindowsForReservation(List<LenientFilingWindow> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LenientFilingWindow item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<RollingSubmissionReservation> deriveRollingSubmissionReservationsFromWindow(List<LenientFilingWindow> items) {
        List<RollingSubmissionReservation> out = new ArrayList<>();
        for (LenientFilingWindow item : items) {
            RollingSubmissionReservation derived = RollingSubmissionReservations.newRollingSubmissionReservation(
                    item.getCode() + "-draft",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeRollingSubmissionReservation(RollingSubmissionReservation item) {
        return LenientFilingWindowPolicies.lenientFilingWindowBucket(item.effectiveVolume());
    }
}
