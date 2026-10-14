package com.acme.finance.revrec.standaloneprice.checkpoint;

import com.acme.finance.revrec.schedule.group.SchedulePreference;
import com.acme.finance.revrec.schedule.group.ScheduleScorePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StandalonePriceClaimFromPreferenceBridge {
    private StandalonePriceClaimFromPreferenceBridge() {}

    public static Map<String, Double> summarizeSchedulePreferencesForClaim(List<SchedulePreference> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SchedulePreference item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<StandalonePriceClaim> deriveStandalonePriceClaimsFromPreference(List<SchedulePreference> items) {
        List<StandalonePriceClaim> out = new ArrayList<>();
        for (SchedulePreference item : items) {
            StandalonePriceClaim derived = StandalonePriceClaims.newStandalonePriceClaim(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String scoreStandalonePriceClaim(StandalonePriceClaim item) {
        return ScheduleScorePolicies.normalizeScheduleScoreCode(item.getCode());
    }
}
