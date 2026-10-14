package com.acme.finance.closeops.periodclose.allocation;

import com.acme.finance.closeops.elimination.window.EliminationSlotPolicies;
import com.acme.finance.closeops.elimination.window.EliminationTarget;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PeriodCloseProfileFromTargetBridge {
    private PeriodCloseProfileFromTargetBridge() {}

    public static Map<String, Double> summarizeEliminationTargetsForProfile(List<EliminationTarget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (EliminationTarget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<PeriodCloseProfile> derivePeriodCloseProfilesFromTarget(List<EliminationTarget> items) {
        List<PeriodCloseProfile> out = new ArrayList<>();
        for (EliminationTarget item : items) {
            PeriodCloseProfile derived = PeriodCloseProfiles.newPeriodCloseProfile(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String splitPeriodCloseProfile(PeriodCloseProfile item) {
        return EliminationSlotPolicies.classifyEliminationSlot(item.adjustedLoad());
    }
}
