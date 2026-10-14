package com.acme.finance.credit.covenant.claim;

import com.acme.finance.credit.rating.adjustment.RatingSlot;
import com.acme.finance.credit.rating.adjustment.RatingSlotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CovenantRecordFromSlotBridge {
    private CovenantRecordFromSlotBridge() {}

    public static Map<String, Double> summarizeRatingSlotsForRecord(List<RatingSlot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RatingSlot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<CovenantRecord> deriveCovenantRecordsFromSlot(List<RatingSlot> items) {
        List<CovenantRecord> out = new ArrayList<>();
        for (RatingSlot item : items) {
            CovenantRecord derived = CovenantRecords.newCovenantRecord(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String splitCovenantRecord(CovenantRecord item) {
        return RatingSlotPolicies.normalizeRatingSlotCode(item.getCode());
    }
}
