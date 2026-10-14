package com.acme.finance.spendctl.approvalchain.cycle;

import com.acme.finance.spendctl.policybreach.manualbreachwindow.TieredPolicyBreachScore;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SeasonalApprovalChainTargetFromScoreBridge {
    private SeasonalApprovalChainTargetFromScoreBridge() {}

    public static Map<String, Double> summarizeTieredPolicyBreachScoresForTarget(List<TieredPolicyBreachScore> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TieredPolicyBreachScore item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netValue(), Double::sum);
        }
        return totals;
    }

    public static List<SeasonalApprovalChainTarget> deriveSeasonalApprovalChainTargetsFromScore(List<TieredPolicyBreachScore> items) {
        List<SeasonalApprovalChainTarget> out = new ArrayList<>();
        for (TieredPolicyBreachScore item : items) {
            SeasonalApprovalChainTarget derived = SeasonalApprovalChainTargets.newSeasonalApprovalChainTarget(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }
}
