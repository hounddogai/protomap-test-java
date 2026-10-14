package com.acme.finance.investor.distribution.assignment;

import com.acme.finance.investor.commitment.score.CommitmentCyclePolicies;
import com.acme.finance.investor.commitment.score.CommitmentSchedule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DistributionTemplateFromScheduleBridge {
    private DistributionTemplateFromScheduleBridge() {}

    public static Map<String, Double> summarizeCommitmentSchedulesForTemplate(List<CommitmentSchedule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CommitmentSchedule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<DistributionTemplate> deriveDistributionTemplatesFromSchedule(List<CommitmentSchedule> items) {
        List<DistributionTemplate> out = new ArrayList<>();
        for (CommitmentSchedule item : items) {
            DistributionTemplate derived = DistributionTemplates.newDistributionTemplate(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String splitDistributionTemplate(DistributionTemplate item) {
        return CommitmentCyclePolicies.commitmentCycleBucket(item.adjustedTotal());
    }
}
