package com.acme.finance.regreport.statutoryreturn.score;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StatutoryReturnAgreementReports {
    private StatutoryReturnAgreementReports() {}

    public static StatutoryReturnAgreementReport buildStatutoryReturnAgreementReport(String title, List<StatutoryReturnAgreement> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (StatutoryReturnAgreement item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new StatutoryReturnAgreementReport(title, totals, counts, clock.now());
    }
}
