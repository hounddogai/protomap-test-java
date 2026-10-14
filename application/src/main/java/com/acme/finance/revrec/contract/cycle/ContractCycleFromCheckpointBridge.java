package com.acme.finance.revrec.contract.cycle;

import com.acme.finance.revrec.performanceobligation.preference.PerformanceObligationCheckpoint;
import com.acme.finance.revrec.performanceobligation.preference.PerformanceObligationPreferencePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ContractCycleFromCheckpointBridge {
    private ContractCycleFromCheckpointBridge() {}

    public static Map<String, Double> summarizePerformanceObligationCheckpointsForCycle(List<PerformanceObligationCheckpoint> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PerformanceObligationCheckpoint item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<ContractCycle> deriveContractCyclesFromCheckpoint(List<PerformanceObligationCheckpoint> items) {
        List<ContractCycle> out = new ArrayList<>();
        for (PerformanceObligationCheckpoint item : items) {
            ContractCycle derived = ContractCycles.newContractCycle(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String classifyContractCycleExtra(ContractCycle item) {
        return PerformanceObligationPreferencePolicies.normalizePerformanceObligationPreferenceCode(item.getCode());
    }
}
