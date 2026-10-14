package com.acme.finance.taxops.withholding.milestone;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class PrimaryWithholdingMilestoneReports {
    private PrimaryWithholdingMilestoneReports() {}

    public static PrimaryWithholdingMilestoneReport buildPrimaryWithholdingMilestoneReport(String title, List<PrimaryWithholdingMilestone> items, Clock clock) {
        Map<String, List<PrimaryWithholdingMilestone>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<PrimaryWithholdingMilestone>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<PrimaryWithholdingMilestone> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.effectiveValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new PrimaryWithholdingMilestoneReport(title, totals, counts, clock.now());
    }
}
