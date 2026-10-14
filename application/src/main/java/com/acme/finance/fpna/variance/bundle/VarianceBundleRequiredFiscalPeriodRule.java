package com.acme.finance.fpna.variance.bundle;

import java.util.ArrayList;
import java.util.List;

public record VarianceBundleRequiredFiscalPeriodRule(String message) implements VarianceBundleRule {
    @Override
    public List<String> check(VarianceBundle item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
