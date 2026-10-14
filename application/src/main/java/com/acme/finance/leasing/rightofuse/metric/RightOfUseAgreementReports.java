package com.acme.finance.leasing.rightofuse.metric;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class RightOfUseAgreementReports {
    private RightOfUseAgreementReports() {}

    public static RightOfUseAgreementReport buildRightOfUseAgreementReport(String title, List<RightOfUseAgreement> items, Clock clock) {
        Map<String, List<RightOfUseAgreement>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<RightOfUseAgreement>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<RightOfUseAgreement> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.effectiveTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new RightOfUseAgreementReport(title, totals, counts, clock.now());
    }
}
