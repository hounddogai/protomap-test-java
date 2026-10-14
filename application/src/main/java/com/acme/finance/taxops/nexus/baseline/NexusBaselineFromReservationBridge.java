package com.acme.finance.taxops.nexus.baseline;

import com.acme.finance.taxops.withholding.reservation.SeasonalWithholdingMilestonePolicies;
import com.acme.finance.taxops.withholding.reservation.WithholdingReservation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class NexusBaselineFromReservationBridge {
    private NexusBaselineFromReservationBridge() {}

    public static Map<String, Double> summarizeWithholdingReservationsForBaseline(List<WithholdingReservation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WithholdingReservation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<NexusBaseline> deriveNexusBaselinesFromReservation(List<WithholdingReservation> items) {
        List<NexusBaseline> out = new ArrayList<>();
        for (WithholdingReservation item : items) {
            NexusBaseline derived = NexusBaselines.newNexusBaseline(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String assignNexusBaseline(NexusBaseline item) {
        return SeasonalWithholdingMilestonePolicies.seasonalWithholdingMilestoneBucket(item.effectiveVolume());
    }
}
