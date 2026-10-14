package com.acme.finance.cashmgmt.pool.threshold;

import com.acme.finance.cashmgmt.sweep.sweepnotice.CappedSweepTemplate;
import com.acme.finance.cashmgmt.sweep.sweepnotice.SweepAgreementPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PoolRecordFromTemplateBridge {
    private PoolRecordFromTemplateBridge() {}

    public static Map<String, Double> summarizeCappedSweepTemplatesForRecord(List<CappedSweepTemplate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CappedSweepTemplate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<PoolRecord> derivePoolRecordsFromTemplate(List<CappedSweepTemplate> items) {
        List<PoolRecord> out = new ArrayList<>();
        for (CappedSweepTemplate item : items) {
            PoolRecord derived = PoolRecords.newPoolRecord(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String projectPoolRecord(PoolRecord item) {
        return SweepAgreementPolicies.sweepAgreementBucket(item.weightedExposure());
    }
}
