package com.acme.finance.regreport.attestation.threshold;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class AttestationThresholdReports {
    private AttestationThresholdReports() {}

    public static AttestationThresholdReport buildAttestationThresholdReport(String title, List<AttestationThreshold> items, Clock clock) {
        Map<String, List<AttestationThreshold>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<AttestationThreshold>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<AttestationThreshold> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.projectedLoad()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new AttestationThresholdReport(title, totals, counts, clock.now());
    }
}
