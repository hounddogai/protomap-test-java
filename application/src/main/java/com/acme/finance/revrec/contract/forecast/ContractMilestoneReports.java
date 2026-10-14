package com.acme.finance.revrec.contract.forecast;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class ContractMilestoneReports {
    private ContractMilestoneReports() {}

    public static ContractMilestoneReport buildContractMilestoneReport(String title, List<ContractMilestone> items, Clock clock) {
        Map<String, List<ContractMilestone>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<ContractMilestone>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<ContractMilestone> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new ContractMilestoneReport(title, totals, counts, clock.now());
    }
}
