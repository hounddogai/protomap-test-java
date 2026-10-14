package com.acme.finance.closeops.elimination.threshold;

import com.acme.finance.closeops.elimination.eliminationcycle.EliminationAgreementPolicies;
import com.acme.finance.closeops.elimination.eliminationcycle.ScheduledEliminationNotice;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduledEliminationEstimateFromNoticeBridge {
    private ScheduledEliminationEstimateFromNoticeBridge() {}

    public static Map<String, Double> summarizeScheduledEliminationNoticesForEstimate(List<ScheduledEliminationNotice> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScheduledEliminationNotice item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netLoad(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduledEliminationEstimate> deriveScheduledEliminationEstimatesFromNotice(List<ScheduledEliminationNotice> items) {
        List<ScheduledEliminationEstimate> out = new ArrayList<>();
        for (ScheduledEliminationNotice item : items) {
            ScheduledEliminationEstimate derived = ScheduledEliminationEstimates.newScheduledEliminationEstimate(
                    item.getCode() + "-next",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String balanceScheduledEliminationEstimate(ScheduledEliminationEstimate item) {
        return EliminationAgreementPolicies.normalizeEliminationAgreementCode(item.getCode());
    }
}
