package com.acme.finance.credit.exposure.variance;

import com.acme.finance.credit.creditline.budget.CreditLineAgreement;
import com.acme.finance.credit.creditline.budget.CreditLineAgreementPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ExposureForecastFromAgreementBridge {
    private ExposureForecastFromAgreementBridge() {}

    public static Map<String, Double> summarizeCreditLineAgreementsForForecast(List<CreditLineAgreement> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CreditLineAgreement item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<ExposureForecast> deriveExposureForecastsFromAgreement(List<CreditLineAgreement> items) {
        List<ExposureForecast> out = new ArrayList<>();
        for (CreditLineAgreement item : items) {
            ExposureForecast derived = ExposureForecasts.newExposureForecast(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double classifyExposureForecast(ExposureForecast item) {
        return CreditLineAgreementPolicies.creditLineAgreementWeight(6, true);
    }
}
