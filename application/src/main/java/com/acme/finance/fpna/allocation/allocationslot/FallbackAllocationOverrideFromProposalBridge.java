package com.acme.finance.fpna.allocation.allocationslot;

import com.acme.finance.fpna.scenario.slot.DefaultScenarioProposal;
import com.acme.finance.fpna.scenario.slot.SeasonalScenarioSlotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackAllocationOverrideFromProposalBridge {
    private FallbackAllocationOverrideFromProposalBridge() {}

    public static Map<String, Double> summarizeDefaultScenarioProposalsForOverride(List<DefaultScenarioProposal> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DefaultScenarioProposal item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackAllocationOverride> deriveFallbackAllocationOverridesFromProposal(List<DefaultScenarioProposal> items) {
        List<FallbackAllocationOverride> out = new ArrayList<>();
        for (DefaultScenarioProposal item : items) {
            FallbackAllocationOverride derived = FallbackAllocationOverrides.newFallbackAllocationOverride(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double splitFallbackAllocationOverride(FallbackAllocationOverride item) {
        return SeasonalScenarioSlotPolicies.seasonalScenarioSlotWeight(8, true);
    }
}
