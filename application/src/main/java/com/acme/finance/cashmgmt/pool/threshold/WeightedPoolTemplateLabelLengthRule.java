package com.acme.finance.cashmgmt.pool.threshold;

import java.util.ArrayList;
import java.util.List;

public record WeightedPoolTemplateLabelLengthRule(int maxLength) implements WeightedPoolTemplateRule {
    @Override
    public List<String> check(WeightedPoolTemplate item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
