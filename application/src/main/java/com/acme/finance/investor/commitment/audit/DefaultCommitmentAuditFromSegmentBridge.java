package com.acme.finance.investor.commitment.audit;

import com.acme.finance.investor.commitment.cycle.CommitmentSegment;
import com.acme.finance.investor.commitment.cycle.SeasonalCommitmentCyclePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DefaultCommitmentAuditFromSegmentBridge {
    private DefaultCommitmentAuditFromSegmentBridge() {}

    public static Map<String, Double> summarizeCommitmentSegmentsForAudit(List<CommitmentSegment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CommitmentSegment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<DefaultCommitmentAudit> deriveDefaultCommitmentAuditsFromSegment(List<CommitmentSegment> items) {
        List<DefaultCommitmentAudit> out = new ArrayList<>();
        for (CommitmentSegment item : items) {
            DefaultCommitmentAudit derived = DefaultCommitmentAudits.newDefaultCommitmentAudit(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeDefaultCommitmentAudit(DefaultCommitmentAudit item) {
        return SeasonalCommitmentCyclePolicies.classifySeasonalCommitmentCycle(item.projectedExposure());
    }
}
