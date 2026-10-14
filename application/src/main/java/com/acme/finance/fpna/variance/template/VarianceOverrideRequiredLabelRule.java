package com.acme.finance.fpna.variance.template;

import java.util.ArrayList;
import java.util.List;

public record VarianceOverrideRequiredLabelRule(String message) implements VarianceOverrideRule {
    @Override
    public List<String> check(VarianceOverride item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
