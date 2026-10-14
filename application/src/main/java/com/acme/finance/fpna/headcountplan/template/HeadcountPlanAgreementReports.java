package com.acme.finance.fpna.headcountplan.template;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class HeadcountPlanAgreementReports {
    private HeadcountPlanAgreementReports() {}

    public static HeadcountPlanAgreementReport buildHeadcountPlanAgreementReport(String title, List<HeadcountPlanAgreement> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (HeadcountPlanAgreement item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new HeadcountPlanAgreementReport(title, totals, counts, clock.now());
    }
}
