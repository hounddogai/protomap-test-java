package com.acme.finance.taxops.taxreturn.plan;

import com.acme.finance.taxops.taxreturn.profile.StrictTaxReturnOverride;
import com.acme.finance.taxops.taxreturn.profile.StrictTaxReturnOverridePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingTaxReturnRecordFromOverrideBridge {
    private PendingTaxReturnRecordFromOverrideBridge() {}

    public static Map<String, Double> summarizeStrictTaxReturnOverridesForRecord(List<StrictTaxReturnOverride> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictTaxReturnOverride item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<PendingTaxReturnRecord> derivePendingTaxReturnRecordsFromOverride(List<StrictTaxReturnOverride> items) {
        List<PendingTaxReturnRecord> out = new ArrayList<>();
        for (StrictTaxReturnOverride item : items) {
            PendingTaxReturnRecord derived = PendingTaxReturnRecords.newPendingTaxReturnRecord(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String resolvePendingTaxReturnRecord(PendingTaxReturnRecord item) {
        return StrictTaxReturnOverridePolicies.normalizeStrictTaxReturnOverrideCode(item.getCode());
    }
}
