package com.acme.finance.taxops.withholding.rule;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class BatchedWithholdingManifestReports {
    private BatchedWithholdingManifestReports() {}

    public static BatchedWithholdingManifestReport buildBatchedWithholdingManifestReport(String title, List<BatchedWithholdingManifest> items, Clock clock) {
        Map<String, List<BatchedWithholdingManifest>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<BatchedWithholdingManifest>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<BatchedWithholdingManifest> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.effectiveValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new BatchedWithholdingManifestReport(title, totals, counts, clock.now());
    }
}
