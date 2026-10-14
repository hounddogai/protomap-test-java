package com.acme.finance.regreport.attestation.ledger;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DefaultAttestationRuleReports {
    private DefaultAttestationRuleReports() {}

    public static DefaultAttestationRuleReport buildDefaultAttestationRuleReport(String title, List<DefaultAttestationRule> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (DefaultAttestationRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new DefaultAttestationRuleReport(title, totals, counts, clock.now());
    }
}
