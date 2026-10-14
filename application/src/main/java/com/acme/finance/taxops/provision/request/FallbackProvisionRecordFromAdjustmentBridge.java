package com.acme.finance.taxops.provision.request;

import com.acme.finance.taxops.provision.provisionpreference.RollingProvisionPreferencePolicies;
import com.acme.finance.taxops.provision.provisionpreference.SeasonalProvisionAdjustment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackProvisionRecordFromAdjustmentBridge {
    private FallbackProvisionRecordFromAdjustmentBridge() {}

    public static Map<String, Double> summarizeSeasonalProvisionAdjustmentsForRecord(List<SeasonalProvisionAdjustment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SeasonalProvisionAdjustment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackProvisionRecord> deriveFallbackProvisionRecordsFromAdjustment(List<SeasonalProvisionAdjustment> items) {
        List<FallbackProvisionRecord> out = new ArrayList<>();
        for (SeasonalProvisionAdjustment item : items) {
            FallbackProvisionRecord derived = FallbackProvisionRecords.newFallbackProvisionRecord(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double scoreFallbackProvisionRecord(FallbackProvisionRecord item) {
        return RollingProvisionPreferencePolicies.rollingProvisionPreferenceWeight(6, true);
    }
}
