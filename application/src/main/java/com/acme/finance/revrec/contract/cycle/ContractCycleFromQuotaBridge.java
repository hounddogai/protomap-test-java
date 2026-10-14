package com.acme.finance.revrec.contract.cycle;

import com.acme.finance.revrec.standaloneprice.quota.StandalonePriceQuota;
import com.acme.finance.revrec.standaloneprice.quota.StandalonePriceTierPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ContractCycleFromQuotaBridge {
    private ContractCycleFromQuotaBridge() {}

    public static Map<String, Double> summarizeStandalonePriceQuotasForCycle(List<StandalonePriceQuota> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StandalonePriceQuota item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<ContractCycle> deriveContractCyclesFromQuota(List<StandalonePriceQuota> items) {
        List<ContractCycle> out = new ArrayList<>();
        for (StandalonePriceQuota item : items) {
            ContractCycle derived = ContractCycles.newContractCycle(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String matchContractCycle(ContractCycle item) {
        return StandalonePriceTierPolicies.classifyStandalonePriceTier(item.effectiveLoad());
    }
}
