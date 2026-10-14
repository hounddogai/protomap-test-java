package com.acme.finance.regreport.attestation.attestationclaim;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class DefaultAttestationClaimReports {
    private DefaultAttestationClaimReports() {}

    public static DefaultAttestationClaimReport buildDefaultAttestationClaimReport(String title, List<DefaultAttestationClaim> items, Clock clock) {
        Map<String, List<DefaultAttestationClaim>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<DefaultAttestationClaim>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<DefaultAttestationClaim> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.projectedTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new DefaultAttestationClaimReport(title, totals, counts, clock.now());
    }
}
