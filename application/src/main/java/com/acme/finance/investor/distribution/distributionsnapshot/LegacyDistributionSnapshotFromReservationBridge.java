package com.acme.finance.investor.distribution.distributionsnapshot;

import com.acme.finance.investor.capitalcall.request.GlobalCapitalCallReservationPolicies;
import com.acme.finance.investor.capitalcall.request.SeasonalCapitalCallReservation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LegacyDistributionSnapshotFromReservationBridge {
    private LegacyDistributionSnapshotFromReservationBridge() {}

    public static Map<String, Double> summarizeSeasonalCapitalCallReservationsForSnapshot(List<SeasonalCapitalCallReservation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SeasonalCapitalCallReservation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveExposure(), Double::sum);
        }
        return totals;
    }

    public static List<LegacyDistributionSnapshot> deriveLegacyDistributionSnapshotsFromReservation(List<SeasonalCapitalCallReservation> items) {
        List<LegacyDistributionSnapshot> out = new ArrayList<>();
        for (SeasonalCapitalCallReservation item : items) {
            LegacyDistributionSnapshot derived = LegacyDistributionSnapshots.newLegacyDistributionSnapshot(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String rankLegacyDistributionSnapshot(LegacyDistributionSnapshot item) {
        return GlobalCapitalCallReservationPolicies.globalCapitalCallReservationBucket(item.netTotal());
    }
}
