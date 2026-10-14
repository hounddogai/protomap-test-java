package com.acme.finance.spendctl.vendorspend.spendmilestone;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class VendorSpendBaselineReports {
    private VendorSpendBaselineReports() {}

    public static VendorSpendBaselineReport buildVendorSpendBaselineReport(String title, List<VendorSpendBaseline> items, Clock clock) {
        Map<String, List<VendorSpendBaseline>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<VendorSpendBaseline>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<VendorSpendBaseline> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new VendorSpendBaselineReport(title, totals, counts, clock.now());
    }
}
