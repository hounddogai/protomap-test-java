package com.acme.finance.regreport.attestation.mapping;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictAttestationDraftReports {
    private StrictAttestationDraftReports() {}

    public static StrictAttestationDraftReport buildStrictAttestationDraftReport(String title, List<StrictAttestationDraft> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (StrictAttestationDraft item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new StrictAttestationDraftReport(title, totals, counts, clock.now());
    }
}
