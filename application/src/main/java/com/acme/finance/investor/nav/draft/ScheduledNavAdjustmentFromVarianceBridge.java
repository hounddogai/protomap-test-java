package com.acme.finance.investor.nav.draft;

import com.acme.finance.investor.commitment.digest.CommitmentVariance;
import com.acme.finance.investor.commitment.digest.CommitmentVariancePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduledNavAdjustmentFromVarianceBridge {
    private ScheduledNavAdjustmentFromVarianceBridge() {}

    public static Map<String, Double> summarizeCommitmentVariancesForAdjustment(List<CommitmentVariance> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CommitmentVariance item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduledNavAdjustment> deriveScheduledNavAdjustmentsFromVariance(List<CommitmentVariance> items) {
        List<ScheduledNavAdjustment> out = new ArrayList<>();
        for (CommitmentVariance item : items) {
            ScheduledNavAdjustment derived = ScheduledNavAdjustments.newScheduledNavAdjustment(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String planScheduledNavAdjustment(ScheduledNavAdjustment item) {
        return CommitmentVariancePolicies.commitmentVarianceBucket(item.netTotal());
    }
}
