package com.acme.finance.fpna.variance.cycle;

import java.util.ArrayList;
import java.util.List;

public record VarianceAdjustmentRequiredCodeRule(String message) implements VarianceAdjustmentRule {
    @Override
    public List<String> check(VarianceAdjustment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
