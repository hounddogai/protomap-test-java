package com.acme.finance.leasing.paymentschedule.agreement;

import com.acme.finance.leasing.remeasurement.adjustment.PendingRemeasurementProposalPolicies;
import com.acme.finance.leasing.remeasurement.adjustment.RemeasurementForecast;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DefaultPaymentScheduleBudgetFromForecastBridge {
    private DefaultPaymentScheduleBudgetFromForecastBridge() {}

    public static Map<String, Double> summarizeRemeasurementForecastsForBudget(List<RemeasurementForecast> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RemeasurementForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netLoad(), Double::sum);
        }
        return totals;
    }

    public static List<DefaultPaymentScheduleBudget> deriveDefaultPaymentScheduleBudgetsFromForecast(List<RemeasurementForecast> items) {
        List<DefaultPaymentScheduleBudget> out = new ArrayList<>();
        for (RemeasurementForecast item : items) {
            DefaultPaymentScheduleBudget derived = DefaultPaymentScheduleBudgets.newDefaultPaymentScheduleBudget(
                    item.getCode() + "-plan",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static String estimateDefaultPaymentScheduleBudget(DefaultPaymentScheduleBudget item) {
        return PendingRemeasurementProposalPolicies.normalizePendingRemeasurementProposalCode(item.getCode());
    }
}
