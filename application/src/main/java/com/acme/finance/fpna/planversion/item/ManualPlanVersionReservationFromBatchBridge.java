package com.acme.finance.fpna.planversion.item;

import com.acme.finance.fpna.headcountplan.preference.HeadcountPlanBatch;
import com.acme.finance.fpna.headcountplan.preference.HeadcountPlanPreferencePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualPlanVersionReservationFromBatchBridge {
    private ManualPlanVersionReservationFromBatchBridge() {}

    public static Map<String, Double> summarizeHeadcountPlanBatchesForReservation(List<HeadcountPlanBatch> items) {
        Map<String, Double> totals = new HashMap<>();
        for (HeadcountPlanBatch item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ManualPlanVersionReservation> deriveManualPlanVersionReservationsFromBatch(List<HeadcountPlanBatch> items) {
        List<ManualPlanVersionReservation> out = new ArrayList<>();
        for (HeadcountPlanBatch item : items) {
            ManualPlanVersionReservation derived = ManualPlanVersionReservations.newManualPlanVersionReservation(
                    item.getCode() + "-draft",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String estimateManualPlanVersionReservation(ManualPlanVersionReservation item) {
        return HeadcountPlanPreferencePolicies.headcountPlanPreferenceBucket(item.weightedValue());
    }
}
