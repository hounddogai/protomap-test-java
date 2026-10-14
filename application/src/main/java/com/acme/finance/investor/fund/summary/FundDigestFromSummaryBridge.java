package com.acme.finance.investor.fund.summary;

import com.acme.finance.investor.commitment.forecast.CommitmentAdjustmentPolicies;
import com.acme.finance.investor.commitment.forecast.CommitmentSummary;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FundDigestFromSummaryBridge {
    private FundDigestFromSummaryBridge() {}

    public static Map<String, Double> summarizeCommitmentSummariesForDigest(List<CommitmentSummary> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CommitmentSummary item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<FundDigest> deriveFundDigestsFromSummary(List<CommitmentSummary> items) {
        List<FundDigest> out = new ArrayList<>();
        for (CommitmentSummary item : items) {
            FundDigest derived = FundDigests.newFundDigest(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String computeFundDigest(FundDigest item) {
        return CommitmentAdjustmentPolicies.commitmentAdjustmentBucket(item.weightedValue());
    }
}
