package com.acme.finance.leasing.amortization.reservation;

import com.acme.finance.leasing.paymentschedule.manifest.BatchedPaymentScheduleManifestPolicies;
import com.acme.finance.leasing.paymentschedule.manifest.BatchedPaymentScheduleReservation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualAmortizationClaimFromReservationBridge {
    private ManualAmortizationClaimFromReservationBridge() {}

    public static Map<String, Double> summarizeBatchedPaymentScheduleReservationsForClaim(List<BatchedPaymentScheduleReservation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BatchedPaymentScheduleReservation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<ManualAmortizationClaim> deriveManualAmortizationClaimsFromReservation(List<BatchedPaymentScheduleReservation> items) {
        List<ManualAmortizationClaim> out = new ArrayList<>();
        for (BatchedPaymentScheduleReservation item : items) {
            ManualAmortizationClaim derived = ManualAmortizationClaims.newManualAmortizationClaim(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String applyManualAmortizationClaim(ManualAmortizationClaim item) {
        return BatchedPaymentScheduleManifestPolicies.batchedPaymentScheduleManifestBucket(item.netLoad());
    }
}
