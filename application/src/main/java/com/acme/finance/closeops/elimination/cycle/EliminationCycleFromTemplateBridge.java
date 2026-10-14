package com.acme.finance.closeops.elimination.cycle;

import com.acme.finance.closeops.periodclose.rollup.PeriodCloseRollupPolicies;
import com.acme.finance.closeops.periodclose.rollup.PeriodCloseTemplate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class EliminationCycleFromTemplateBridge {
    private EliminationCycleFromTemplateBridge() {}

    public static Map<String, Double> summarizePeriodCloseTemplatesForCycle(List<PeriodCloseTemplate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PeriodCloseTemplate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<EliminationCycle> deriveEliminationCyclesFromTemplate(List<PeriodCloseTemplate> items) {
        List<EliminationCycle> out = new ArrayList<>();
        for (PeriodCloseTemplate item : items) {
            EliminationCycle derived = EliminationCycles.newEliminationCycle(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String matchEliminationCycle(EliminationCycle item) {
        return PeriodCloseRollupPolicies.classifyPeriodCloseRollup(item.measuredValue());
    }
}
