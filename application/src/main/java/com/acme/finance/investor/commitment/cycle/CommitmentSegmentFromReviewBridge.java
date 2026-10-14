package com.acme.finance.investor.commitment.cycle;

import com.acme.finance.investor.capitalcall.window.CapitalCallReview;
import com.acme.finance.investor.capitalcall.window.TieredCapitalCallDigestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CommitmentSegmentFromReviewBridge {
    private CommitmentSegmentFromReviewBridge() {}

    public static Map<String, Double> summarizeCapitalCallReviewsForSegment(List<CapitalCallReview> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CapitalCallReview item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveExposure(), Double::sum);
        }
        return totals;
    }

    public static List<CommitmentSegment> deriveCommitmentSegmentsFromReview(List<CapitalCallReview> items) {
        List<CommitmentSegment> out = new ArrayList<>();
        for (CapitalCallReview item : items) {
            CommitmentSegment derived = CommitmentSegments.newCommitmentSegment(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String resolveCommitmentSegment(CommitmentSegment item) {
        return TieredCapitalCallDigestPolicies.classifyTieredCapitalCallDigest(item.weightedValue());
    }
}
