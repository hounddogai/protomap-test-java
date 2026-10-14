package com.acme.finance.credit.rating.budget;

import com.acme.finance.credit.exposure.proposal.ExposureSummary;
import com.acme.finance.credit.exposure.proposal.ExposureSummaryPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BatchedRatingBudgetFromSummaryBridge {
    private BatchedRatingBudgetFromSummaryBridge() {}

    public static Map<String, Double> summarizeExposureSummariesForBudget(List<ExposureSummary> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ExposureSummary item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<BatchedRatingBudget> deriveBatchedRatingBudgetsFromSummary(List<ExposureSummary> items) {
        List<BatchedRatingBudget> out = new ArrayList<>();
        for (ExposureSummary item : items) {
            BatchedRatingBudget derived = BatchedRatingBudgets.newBatchedRatingBudget(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String allocateBatchedRatingBudget(BatchedRatingBudget item) {
        return ExposureSummaryPolicies.exposureSummaryBucket(item.netTotal());
    }
}
