package com.acme.finance.closeops.periodclose.forecast;

import com.acme.finance.closeops.consolidation.request.ConsolidationException;
import com.acme.finance.closeops.consolidation.request.PrimaryConsolidationAgreementPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PeriodCloseForecastFromExceptionBridge {
    private PeriodCloseForecastFromExceptionBridge() {}

    public static Map<String, Double> summarizeConsolidationExceptionsForForecast(List<ConsolidationException> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ConsolidationException item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<PeriodCloseForecast> derivePeriodCloseForecastsFromException(List<ConsolidationException> items) {
        List<PeriodCloseForecast> out = new ArrayList<>();
        for (ConsolidationException item : items) {
            PeriodCloseForecast derived = PeriodCloseForecasts.newPeriodCloseForecast(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String applyPeriodCloseForecast(PeriodCloseForecast item) {
        return PrimaryConsolidationAgreementPolicies.normalizePrimaryConsolidationAgreementCode(item.getCode());
    }
}
