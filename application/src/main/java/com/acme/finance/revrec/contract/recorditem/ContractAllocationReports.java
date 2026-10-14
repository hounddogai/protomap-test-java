package com.acme.finance.revrec.contract.recorditem;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class ContractAllocationReports {
    private ContractAllocationReports() {}

    public static ContractAllocationReport buildContractAllocationReport(String title, List<ContractAllocation> items, Clock clock) {
        Map<String, List<ContractAllocation>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<ContractAllocation>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<ContractAllocation> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new ContractAllocationReport(title, totals, counts, clock.now());
    }
}
