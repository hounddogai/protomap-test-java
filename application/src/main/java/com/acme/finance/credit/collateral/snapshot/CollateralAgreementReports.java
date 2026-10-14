package com.acme.finance.credit.collateral.snapshot;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class CollateralAgreementReports {
    private CollateralAgreementReports() {}

    public static CollateralAgreementReport buildCollateralAgreementReport(String title, List<CollateralAgreement> items, Clock clock) {
        Map<String, List<CollateralAgreement>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<CollateralAgreement>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<CollateralAgreement> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new CollateralAgreementReport(title, totals, counts, clock.now());
    }
}
