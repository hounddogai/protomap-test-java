package com.acme.finance.revrec.performanceobligation.window;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationManifestActiveGuardRule(double limit) implements PerformanceObligationManifestRule {
    @Override
    public List<String> check(PerformanceObligationManifest item) {
        if (item.isActive() && item.getCost() > limit) {
            return new ArrayList<>(List.of(String.format("cost %s exceeds %s while active", item.getCost(), limit)));
        }
        return new ArrayList<>();
    }
}
