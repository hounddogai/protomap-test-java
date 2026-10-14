package com.acme.finance.spendctl.vendorspend.request;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class VendorSpendRequestReports {
    private VendorSpendRequestReports() {}

    public static VendorSpendRequestReport buildVendorSpendRequestReport(String title, List<VendorSpendRequest> items, Clock clock) {
        Map<String, List<VendorSpendRequest>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<VendorSpendRequest>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<VendorSpendRequest> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new VendorSpendRequestReport(title, totals, counts, clock.now());
    }
}
