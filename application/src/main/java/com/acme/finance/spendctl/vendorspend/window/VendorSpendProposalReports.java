package com.acme.finance.spendctl.vendorspend.window;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class VendorSpendProposalReports {
    private VendorSpendProposalReports() {}

    public static VendorSpendProposalReport buildVendorSpendProposalReport(String title, List<VendorSpendProposal> items, Clock clock) {
        Map<String, List<VendorSpendProposal>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<VendorSpendProposal>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<VendorSpendProposal> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.measuredValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new VendorSpendProposalReport(title, totals, counts, clock.now());
    }
}
