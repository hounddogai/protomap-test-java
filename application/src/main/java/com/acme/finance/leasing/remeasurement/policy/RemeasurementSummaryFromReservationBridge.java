package com.acme.finance.leasing.remeasurement.policy;

import com.acme.finance.leasing.paymentschedule.score.PaymentScheduleReservation;
import com.acme.finance.leasing.paymentschedule.score.PaymentScheduleScorePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RemeasurementSummaryFromReservationBridge {
    private RemeasurementSummaryFromReservationBridge() {}

    public static Map<String, Double> summarizePaymentScheduleReservationsForSummary(List<PaymentScheduleReservation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PaymentScheduleReservation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<RemeasurementSummary> deriveRemeasurementSummariesFromReservation(List<PaymentScheduleReservation> items) {
        List<RemeasurementSummary> out = new ArrayList<>();
        for (PaymentScheduleReservation item : items) {
            RemeasurementSummary derived = RemeasurementSummaries.newRemeasurementSummary(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String matchRemeasurementSummary(RemeasurementSummary item) {
        return PaymentScheduleScorePolicies.paymentScheduleScoreBucket(item.weightedLoad());
    }
}
