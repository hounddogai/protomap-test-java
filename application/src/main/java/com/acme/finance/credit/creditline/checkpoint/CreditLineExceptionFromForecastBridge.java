package com.acme.finance.credit.creditline.checkpoint;

import com.acme.finance.credit.limitbreach.breachagreement.LimitBreachForecast;
import com.acme.finance.credit.limitbreach.breachagreement.LimitBreachForecastPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CreditLineExceptionFromForecastBridge {
    private CreditLineExceptionFromForecastBridge() {}

    public static Map<String, Double> summarizeLimitBreachForecastsForException(List<LimitBreachForecast> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LimitBreachForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<CreditLineException> deriveCreditLineExceptionsFromForecast(List<LimitBreachForecast> items) {
        List<CreditLineException> out = new ArrayList<>();
        for (LimitBreachForecast item : items) {
            CreditLineException derived = CreditLineExceptions.newCreditLineException(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String splitCreditLineException(CreditLineException item) {
        return LimitBreachForecastPolicies.limitBreachForecastBucket(item.weightedTotal());
    }
}
