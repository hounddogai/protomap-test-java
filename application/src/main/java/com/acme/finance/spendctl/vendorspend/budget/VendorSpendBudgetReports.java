package com.acme.finance.spendctl.vendorspend.budget;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class VendorSpendBudgetReports {
    private VendorSpendBudgetReports() {}

    public static VendorSpendBudgetReport buildVendorSpendBudgetReport(String title, List<VendorSpendBudget> items, Clock clock) {
        Map<String, List<VendorSpendBudget>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<VendorSpendBudget>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<VendorSpendBudget> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new VendorSpendBudgetReport(title, totals, counts, clock.now());
    }
}
