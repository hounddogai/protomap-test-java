package com.acme.finance.cashmgmt.bankstatement.variance;

import com.acme.finance.cashmgmt.forecast.reservation.ForecastReview;
import com.acme.finance.cashmgmt.forecast.reservation.WeightedForecastReservationPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BankStatementVarianceFromReviewBridge {
    private BankStatementVarianceFromReviewBridge() {}

    public static Map<String, Double> summarizeForecastReviewsForVariance(List<ForecastReview> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ForecastReview item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<BankStatementVariance> deriveBankStatementVariancesFromReview(List<ForecastReview> items) {
        List<BankStatementVariance> out = new ArrayList<>();
        for (ForecastReview item : items) {
            BankStatementVariance derived = BankStatementVariances.newBankStatementVariance(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double scoreBankStatementVariance(BankStatementVariance item) {
        return WeightedForecastReservationPolicies.weightedForecastReservationWeight(2, true);
    }
}
