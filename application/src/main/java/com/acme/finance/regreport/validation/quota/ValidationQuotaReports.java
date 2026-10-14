package com.acme.finance.regreport.validation.quota;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class ValidationQuotaReports {
    private ValidationQuotaReports() {}

    public static ValidationQuotaReport buildValidationQuotaReport(String title, List<ValidationQuota> items, Clock clock) {
        Map<String, List<ValidationQuota>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<ValidationQuota>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<ValidationQuota> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.projectedTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new ValidationQuotaReport(title, totals, counts, clock.now());
    }
}
