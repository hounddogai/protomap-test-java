package com.acme.finance.spendctl.vendorspend.bundle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class VendorSpendProfileReports {
    private VendorSpendProfileReports() {}

    public static VendorSpendProfileReport buildVendorSpendProfileReport(String title, List<VendorSpendProfile> items, Clock clock) {
        Map<String, List<VendorSpendProfile>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<VendorSpendProfile>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<VendorSpendProfile> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new VendorSpendProfileReport(title, totals, counts, clock.now());
    }
}
