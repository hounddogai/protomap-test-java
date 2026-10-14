package com.acme.finance.cashmgmt.bankstatement.overrideitem;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class BankStatementOverrideReports {
    private BankStatementOverrideReports() {}

    public static BankStatementOverrideReport buildBankStatementOverrideReport(String title, List<BankStatementOverride> items, Clock clock) {
        Map<String, List<BankStatementOverride>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<BankStatementOverride>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<BankStatementOverride> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new BankStatementOverrideReport(title, totals, counts, clock.now());
    }
}
