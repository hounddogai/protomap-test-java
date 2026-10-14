package com.acme.finance.cashmgmt.cashposition.reservation;

import com.acme.finance.cashmgmt.forecast.exception.ForecastException;
import com.acme.finance.cashmgmt.forecast.exception.ForecastVariancePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AdaptiveCashPositionRequestFromExceptionBridge {
    private AdaptiveCashPositionRequestFromExceptionBridge() {}

    public static Map<String, Double> summarizeForecastExceptionsForRequest(List<ForecastException> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ForecastException item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<AdaptiveCashPositionRequest> deriveAdaptiveCashPositionRequestsFromException(List<ForecastException> items) {
        List<AdaptiveCashPositionRequest> out = new ArrayList<>();
        for (ForecastException item : items) {
            AdaptiveCashPositionRequest derived = AdaptiveCashPositionRequests.newAdaptiveCashPositionRequest(
                    item.getCode() + "-plan",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String mergeAdaptiveCashPositionRequest(AdaptiveCashPositionRequest item) {
        return ForecastVariancePolicies.classifyForecastVariance(item.adjustedTotal());
    }
}
