package com.acme.finance.closeops.elimination.estimate;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class EliminationManifestReports {
    private EliminationManifestReports() {}

    public static EliminationManifestReport buildEliminationManifestReport(String title, List<EliminationManifest> items, Clock clock) {
        Map<String, List<EliminationManifest>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<EliminationManifest>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<EliminationManifest> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new EliminationManifestReport(title, totals, counts, clock.now());
    }
}
