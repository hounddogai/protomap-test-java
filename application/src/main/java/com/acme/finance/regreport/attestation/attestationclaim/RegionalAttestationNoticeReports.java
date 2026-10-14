package com.acme.finance.regreport.attestation.attestationclaim;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalAttestationNoticeReports {
    private RegionalAttestationNoticeReports() {}

    public static RegionalAttestationNoticeReport buildRegionalAttestationNoticeReport(String title, List<RegionalAttestationNotice> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RegionalAttestationNotice item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RegionalAttestationNoticeReport(title, totals, counts, clock.now());
    }
}
