package com.acme.finance.credit.covenant.claim;

import com.acme.finance.credit.covenant.preference.CovenantOverride;
import com.acme.finance.credit.covenant.preference.CovenantOverridePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CovenantRecordFromOverrideBridge {
    private CovenantRecordFromOverrideBridge() {}

    public static Map<String, Double> summarizeCovenantOverridesForRecord(List<CovenantOverride> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CovenantOverride item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<CovenantRecord> deriveCovenantRecordsFromOverride(List<CovenantOverride> items) {
        List<CovenantRecord> out = new ArrayList<>();
        for (CovenantOverride item : items) {
            CovenantRecord derived = CovenantRecords.newCovenantRecord(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String resolveCovenantRecord(CovenantRecord item) {
        return CovenantOverridePolicies.normalizeCovenantOverrideCode(item.getCode());
    }
}
