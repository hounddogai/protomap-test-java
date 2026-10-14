package com.acme.finance.revrec.schedule.agreement;

import com.acme.finance.revrec.contract.forecast.ContractReservation;
import com.acme.finance.revrec.contract.forecast.ContractReservationPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LegacyScheduleSnapshotFromReservationBridge {
    private LegacyScheduleSnapshotFromReservationBridge() {}

    public static Map<String, Double> summarizeContractReservationsForSnapshot(List<ContractReservation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ContractReservation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<LegacyScheduleSnapshot> deriveLegacyScheduleSnapshotsFromReservation(List<ContractReservation> items) {
        List<LegacyScheduleSnapshot> out = new ArrayList<>();
        for (ContractReservation item : items) {
            LegacyScheduleSnapshot derived = LegacyScheduleSnapshots.newLegacyScheduleSnapshot(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeLegacyScheduleSnapshot(LegacyScheduleSnapshot item) {
        return ContractReservationPolicies.classifyContractReservation(item.adjustedVolume());
    }
}
