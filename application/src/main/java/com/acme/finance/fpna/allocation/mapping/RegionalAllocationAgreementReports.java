package com.acme.finance.fpna.allocation.mapping;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalAllocationAgreementReports {
    private RegionalAllocationAgreementReports() {}

    public static RegionalAllocationAgreementReport buildRegionalAllocationAgreementReport(String title, List<RegionalAllocationAgreement> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RegionalAllocationAgreement item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RegionalAllocationAgreementReport(title, totals, counts, clock.now());
    }
}
