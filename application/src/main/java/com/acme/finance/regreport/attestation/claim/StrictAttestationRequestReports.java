package com.acme.finance.regreport.attestation.claim;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class StrictAttestationRequestReports {
    private StrictAttestationRequestReports() {}

    public static StrictAttestationRequestReport buildStrictAttestationRequestReport(String title, List<StrictAttestationRequest> items, Clock clock) {
        Map<String, List<StrictAttestationRequest>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<StrictAttestationRequest>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<StrictAttestationRequest> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.projectedVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new StrictAttestationRequestReport(title, totals, counts, clock.now());
    }
}
