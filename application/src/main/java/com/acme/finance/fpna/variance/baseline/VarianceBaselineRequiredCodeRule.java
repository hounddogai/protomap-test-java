package com.acme.finance.fpna.variance.baseline;

import java.util.ArrayList;
import java.util.List;

public record VarianceBaselineRequiredCodeRule(String message) implements VarianceBaselineRule {
    @Override
    public List<String> check(VarianceBaseline item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
