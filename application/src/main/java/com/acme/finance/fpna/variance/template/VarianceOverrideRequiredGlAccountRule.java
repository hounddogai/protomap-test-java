package com.acme.finance.fpna.variance.template;

import java.util.ArrayList;
import java.util.List;

public record VarianceOverrideRequiredGlAccountRule(String message) implements VarianceOverrideRule {
    @Override
    public List<String> check(VarianceOverride item) {
        if ("".equals(item.getGlAccount().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
