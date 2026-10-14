package com.acme.finance.fpna.headcountplan.baseline;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class HeadcountPlanDraftReports {
    private HeadcountPlanDraftReports() {}

    public static HeadcountPlanDraftReport buildHeadcountPlanDraftReport(String title, List<HeadcountPlanDraft> items, Clock clock) {
        Map<String, List<HeadcountPlanDraft>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<HeadcountPlanDraft>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<HeadcountPlanDraft> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.projectedExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new HeadcountPlanDraftReport(title, totals, counts, clock.now());
    }
}
