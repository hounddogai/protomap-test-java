package com.acme.finance.taxops.taxreturn.recorditem;

import com.acme.finance.taxops.nexus.adjustment.DefaultNexusAdjustment;
import com.acme.finance.taxops.nexus.adjustment.RollingNexusMappingPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduledTaxReturnRecordFromAdjustmentBridge {
    private ScheduledTaxReturnRecordFromAdjustmentBridge() {}

    public static Map<String, Double> summarizeDefaultNexusAdjustmentsForRecord(List<DefaultNexusAdjustment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DefaultNexusAdjustment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduledTaxReturnRecord> deriveScheduledTaxReturnRecordsFromAdjustment(List<DefaultNexusAdjustment> items) {
        List<ScheduledTaxReturnRecord> out = new ArrayList<>();
        for (DefaultNexusAdjustment item : items) {
            ScheduledTaxReturnRecord derived = ScheduledTaxReturnRecords.newScheduledTaxReturnRecord(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String mergeScheduledTaxReturnRecord(ScheduledTaxReturnRecord item) {
        return RollingNexusMappingPolicies.rollingNexusMappingBucket(item.projectedVolume());
    }
}
