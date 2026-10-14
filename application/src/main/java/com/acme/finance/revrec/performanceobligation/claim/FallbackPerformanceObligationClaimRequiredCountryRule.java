package com.acme.finance.revrec.performanceobligation.claim;

import java.util.ArrayList;
import java.util.List;

public record FallbackPerformanceObligationClaimRequiredCountryRule(
        String message) implements FallbackPerformanceObligationClaimRule {
    @Override
    public List<String> check(FallbackPerformanceObligationClaim item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
