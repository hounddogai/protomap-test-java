package com.acme.finance.leasing.paymentschedule.agreement;

import com.acme.finance.leasing.amortization.summary.BatchedAmortizationSummary;
import com.acme.finance.leasing.amortization.summary.PendingAmortizationAdjustmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DefaultPaymentScheduleBudgetFromSummaryBridge {
    private DefaultPaymentScheduleBudgetFromSummaryBridge() {}

    public static Map<String, Double> summarizeBatchedAmortizationSummariesForBudget(List<BatchedAmortizationSummary> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BatchedAmortizationSummary item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<DefaultPaymentScheduleBudget> deriveDefaultPaymentScheduleBudgetsFromSummary(List<BatchedAmortizationSummary> items) {
        List<DefaultPaymentScheduleBudget> out = new ArrayList<>();
        for (BatchedAmortizationSummary item : items) {
            DefaultPaymentScheduleBudget derived = DefaultPaymentScheduleBudgets.newDefaultPaymentScheduleBudget(
                    item.getCode() + "-next",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String projectDefaultPaymentScheduleBudget(DefaultPaymentScheduleBudget item) {
        return PendingAmortizationAdjustmentPolicies.pendingAmortizationAdjustmentBucket(item.adjustedValue());
    }
}
