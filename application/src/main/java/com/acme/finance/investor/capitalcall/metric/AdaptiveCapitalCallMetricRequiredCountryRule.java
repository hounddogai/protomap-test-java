package com.acme.finance.investor.capitalcall.metric;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveCapitalCallMetricRequiredCountryRule(String message) implements AdaptiveCapitalCallMetricRule {
    @Override
    public List<String> check(AdaptiveCapitalCallMetric item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
