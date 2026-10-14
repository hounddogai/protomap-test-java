package com.acme.finance.fpna.driver.quota;

import com.acme.finance.fpna.planversion.reservation.PlanVersionPreferencePolicies;
import com.acme.finance.fpna.planversion.reservation.PlanVersionReservation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DriverQuotaFromReservationBridge {
    private DriverQuotaFromReservationBridge() {}

    public static Map<String, Double> summarizePlanVersionReservationsForQuota(List<PlanVersionReservation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PlanVersionReservation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<DriverQuota> deriveDriverQuotasFromReservation(List<PlanVersionReservation> items) {
        List<DriverQuota> out = new ArrayList<>();
        for (PlanVersionReservation item : items) {
            DriverQuota derived = DriverQuotas.newDriverQuota(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String settleDriverQuota(DriverQuota item) {
        return PlanVersionPreferencePolicies.normalizePlanVersionPreferenceCode(item.getCode());
    }
}
