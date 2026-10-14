package com.acme.finance.investor.fund.proposal;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class FundExceptionReports {
    private FundExceptionReports() {}

    public static FundExceptionReport buildFundExceptionReport(String title, List<FundException> items, Clock clock) {
        Map<String, List<FundException>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<FundException>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<FundException> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new FundExceptionReport(title, totals, counts, clock.now());
    }
}
