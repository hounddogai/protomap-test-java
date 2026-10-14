package com.acme.finance.regreport.statutoryreturn.assignment;

import com.acme.finance.regreport.statutoryreturn.returngroup.TieredStatutoryReturnSnapshot;
import com.acme.finance.regreport.statutoryreturn.returngroup.TieredStatutoryReturnSnapshotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StatutoryReturnReservationFromSnapshotBridge {
    private StatutoryReturnReservationFromSnapshotBridge() {}

    public static Map<String, Double> summarizeTieredStatutoryReturnSnapshotsForReservation(List<TieredStatutoryReturnSnapshot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TieredStatutoryReturnSnapshot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<StatutoryReturnReservation> deriveStatutoryReturnReservationsFromSnapshot(List<TieredStatutoryReturnSnapshot> items) {
        List<StatutoryReturnReservation> out = new ArrayList<>();
        for (TieredStatutoryReturnSnapshot item : items) {
            StatutoryReturnReservation derived = StatutoryReturnReservations.newStatutoryReturnReservation(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double mergeStatutoryReturnReservation(StatutoryReturnReservation item) {
        return TieredStatutoryReturnSnapshotPolicies.tieredStatutoryReturnSnapshotWeight(2, true);
    }
}
