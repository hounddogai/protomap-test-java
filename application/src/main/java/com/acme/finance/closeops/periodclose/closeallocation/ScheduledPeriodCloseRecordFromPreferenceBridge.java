package com.acme.finance.closeops.periodclose.closeallocation;

import com.acme.finance.closeops.accrual.preference.AdaptiveAccrualEntryPolicies;
import com.acme.finance.closeops.accrual.preference.LegacyAccrualPreference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduledPeriodCloseRecordFromPreferenceBridge {
    private ScheduledPeriodCloseRecordFromPreferenceBridge() {}

    public static Map<String, Double> summarizeLegacyAccrualPreferencesForRecord(List<LegacyAccrualPreference> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyAccrualPreference item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduledPeriodCloseRecord> deriveScheduledPeriodCloseRecordsFromPreference(List<LegacyAccrualPreference> items) {
        List<ScheduledPeriodCloseRecord> out = new ArrayList<>();
        for (LegacyAccrualPreference item : items) {
            ScheduledPeriodCloseRecord derived = ScheduledPeriodCloseRecords.newScheduledPeriodCloseRecord(
                    item.getCode() + "-draft",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String scoreScheduledPeriodCloseRecord(ScheduledPeriodCloseRecord item) {
        return AdaptiveAccrualEntryPolicies.adaptiveAccrualEntryBucket(item.projectedTotal());
    }
}
