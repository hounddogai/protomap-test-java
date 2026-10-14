package com.acme.finance.fpna.variance.request;

import com.acme.finance.fpna.driver.rule.StrictDriverLedger;
import com.acme.finance.fpna.driver.rule.TieredDriverBaselinePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class VarianceMilestoneFromLedgerBridge {
    private VarianceMilestoneFromLedgerBridge() {}

    public static Map<String, Double> summarizeStrictDriverLedgersForMilestone(List<StrictDriverLedger> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictDriverLedger item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<VarianceMilestone> deriveVarianceMilestonesFromLedger(List<StrictDriverLedger> items) {
        List<VarianceMilestone> out = new ArrayList<>();
        for (StrictDriverLedger item : items) {
            VarianceMilestone derived = VarianceMilestones.newVarianceMilestone(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String mergeVarianceMilestone(VarianceMilestone item) {
        return TieredDriverBaselinePolicies.classifyTieredDriverBaseline(item.adjustedValue());
    }
}
