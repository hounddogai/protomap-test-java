package com.acme.finance.cashmgmt.bankstatement.metric;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class GlobalBankStatementProfileReports {
    private GlobalBankStatementProfileReports() {}

    public static GlobalBankStatementProfileReport buildGlobalBankStatementProfileReport(String title, List<GlobalBankStatementProfile> items, Clock clock) {
        Map<String, List<GlobalBankStatementProfile>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<GlobalBankStatementProfile>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<GlobalBankStatementProfile> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new GlobalBankStatementProfileReport(title, totals, counts, clock.now());
    }
}
