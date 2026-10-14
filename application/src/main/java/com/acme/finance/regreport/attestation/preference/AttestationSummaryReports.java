package com.acme.finance.regreport.attestation.preference;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class AttestationSummaryReports {
    private AttestationSummaryReports() {}

    public static AttestationSummaryReport buildAttestationSummaryReport(String title, List<AttestationSummary> items, Clock clock) {
        Map<String, List<AttestationSummary>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<AttestationSummary>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<AttestationSummary> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netLoad()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new AttestationSummaryReport(title, totals, counts, clock.now());
    }
}
