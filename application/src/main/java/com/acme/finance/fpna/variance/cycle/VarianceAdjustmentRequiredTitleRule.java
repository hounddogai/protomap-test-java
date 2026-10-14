package com.acme.finance.fpna.variance.cycle;

import java.util.ArrayList;
import java.util.List;

public record VarianceAdjustmentRequiredTitleRule(String message) implements VarianceAdjustmentRule {
    @Override
    public List<String> check(VarianceAdjustment item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
