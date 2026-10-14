package com.acme.finance.fpna.headcountplan.manifest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class HeadcountPlanManifestReports {
    private HeadcountPlanManifestReports() {}

    public static HeadcountPlanManifestReport buildHeadcountPlanManifestReport(String title, List<HeadcountPlanManifest> items, Clock clock) {
        Map<String, List<HeadcountPlanManifest>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<HeadcountPlanManifest>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<HeadcountPlanManifest> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.measuredValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new HeadcountPlanManifestReport(title, totals, counts, clock.now());
    }
}
