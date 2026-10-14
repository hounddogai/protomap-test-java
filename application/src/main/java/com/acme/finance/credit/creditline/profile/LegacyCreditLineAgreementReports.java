package com.acme.finance.credit.creditline.profile;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyCreditLineAgreementReports {
    private LegacyCreditLineAgreementReports() {}

    public static LegacyCreditLineAgreementReport buildLegacyCreditLineAgreementReport(String title, List<LegacyCreditLineAgreement> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LegacyCreditLineAgreement item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LegacyCreditLineAgreementReport(title, totals, counts, clock.now());
    }
}
