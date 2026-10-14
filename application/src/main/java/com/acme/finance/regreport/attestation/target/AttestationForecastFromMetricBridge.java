package com.acme.finance.regreport.attestation.target;

import com.acme.finance.regreport.validation.milestone.FallbackValidationDraftPolicies;
import com.acme.finance.regreport.validation.milestone.ValidationMetric;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AttestationForecastFromMetricBridge {
    private AttestationForecastFromMetricBridge() {}

    public static Map<String, Double> summarizeValidationMetricsForForecast(List<ValidationMetric> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ValidationMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<AttestationForecast> deriveAttestationForecastsFromMetric(List<ValidationMetric> items) {
        List<AttestationForecast> out = new ArrayList<>();
        for (ValidationMetric item : items) {
            AttestationForecast derived = AttestationForecasts.newAttestationForecast(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String estimateAttestationForecast(AttestationForecast item) {
        return FallbackValidationDraftPolicies.normalizeFallbackValidationDraftCode(item.getCode());
    }
}
