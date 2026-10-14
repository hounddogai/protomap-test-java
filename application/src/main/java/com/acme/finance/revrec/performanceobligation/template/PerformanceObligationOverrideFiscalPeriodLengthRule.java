package com.acme.finance.revrec.performanceobligation.template;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationOverrideFiscalPeriodLengthRule(
        int maxLength) implements PerformanceObligationOverrideRule {
    @Override
    public List<String> check(PerformanceObligationOverride item) {
        int size = item.getFiscalPeriod().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("fiscal period is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
