package com.acme.finance.revrec.standaloneprice.draft;

import com.acme.finance.revrec.contract.rollup.ContractRollup;
import com.acme.finance.revrec.contract.rollup.SeasonalContractAllocationPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RollingStandalonePriceGroupFromRollupBridge {
    private RollingStandalonePriceGroupFromRollupBridge() {}

    public static Map<String, Double> summarizeContractRollupsForGroup(List<ContractRollup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ContractRollup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<RollingStandalonePriceGroup> deriveRollingStandalonePriceGroupsFromRollup(List<ContractRollup> items) {
        List<RollingStandalonePriceGroup> out = new ArrayList<>();
        for (ContractRollup item : items) {
            RollingStandalonePriceGroup derived = RollingStandalonePriceGroups.newRollingStandalonePriceGroup(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String rankRollingStandalonePriceGroup(RollingStandalonePriceGroup item) {
        return SeasonalContractAllocationPolicies.classifySeasonalContractAllocation(item.weightedValue());
    }
}
