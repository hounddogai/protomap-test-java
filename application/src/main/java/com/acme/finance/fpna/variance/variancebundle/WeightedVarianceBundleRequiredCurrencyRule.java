package com.acme.finance.fpna.variance.variancebundle;

import java.util.ArrayList;
import java.util.List;

public record WeightedVarianceBundleRequiredCurrencyRule(String message) implements WeightedVarianceBundleRule {
    @Override
    public List<String> check(WeightedVarianceBundle item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
