package com.acme.finance.regreport.statutoryreturn.request;

import com.acme.finance.regreport.filing.baseline.FilingException;
import com.acme.finance.regreport.filing.baseline.FilingReviewPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LegacyStatutoryReturnReservationFromExceptionBridge {
    private LegacyStatutoryReturnReservationFromExceptionBridge() {}

    public static Map<String, Double> summarizeFilingExceptionsForReservation(List<FilingException> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FilingException item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<LegacyStatutoryReturnReservation> deriveLegacyStatutoryReturnReservationsFromException(List<FilingException> items) {
        List<LegacyStatutoryReturnReservation> out = new ArrayList<>();
        for (FilingException item : items) {
            LegacyStatutoryReturnReservation derived = LegacyStatutoryReturnReservations.newLegacyStatutoryReturnReservation(
                    item.getCode() + "-draft",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String scoreLegacyStatutoryReturnReservation(LegacyStatutoryReturnReservation item) {
        return FilingReviewPolicies.classifyFilingReview(item.projectedExposure());
    }
}
