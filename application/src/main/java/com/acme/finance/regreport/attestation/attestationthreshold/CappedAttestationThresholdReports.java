package com.acme.finance.regreport.attestation.attestationthreshold;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class CappedAttestationThresholdReports {
    private CappedAttestationThresholdReports() {}

    public static CappedAttestationThresholdReport buildCappedAttestationThresholdReport(String title, List<CappedAttestationThreshold> items, Clock clock) {
        Map<String, List<CappedAttestationThreshold>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<CappedAttestationThreshold>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<CappedAttestationThreshold> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new CappedAttestationThresholdReport(title, totals, counts, clock.now());
    }
}
