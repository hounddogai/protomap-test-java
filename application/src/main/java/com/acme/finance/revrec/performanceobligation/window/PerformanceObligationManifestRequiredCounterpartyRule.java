package com.acme.finance.revrec.performanceobligation.window;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationManifestRequiredCounterpartyRule(
        String message) implements PerformanceObligationManifestRule {
    @Override
    public List<String> check(PerformanceObligationManifest item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
