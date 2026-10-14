package com.acme.finance.credit.covenant.recorditem;

import com.acme.finance.credit.exposure.entry.TieredExposureQuota;
import com.acme.finance.credit.exposure.entry.TieredExposureQuotaPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LegacyCovenantRecordFromQuotaBridge {
    private LegacyCovenantRecordFromQuotaBridge() {}

    public static Map<String, Double> summarizeTieredExposureQuotasForRecord(List<TieredExposureQuota> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TieredExposureQuota item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<LegacyCovenantRecord> deriveLegacyCovenantRecordsFromQuota(List<TieredExposureQuota> items) {
        List<LegacyCovenantRecord> out = new ArrayList<>();
        for (TieredExposureQuota item : items) {
            LegacyCovenantRecord derived = LegacyCovenantRecords.newLegacyCovenantRecord(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String computeLegacyCovenantRecord(LegacyCovenantRecord item) {
        return TieredExposureQuotaPolicies.normalizeTieredExposureQuotaCode(item.getCode());
    }
}
