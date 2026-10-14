package com.acme.finance.cashmgmt.pool.threshold;

import java.util.ArrayList;
import java.util.List;

public record WeightedPoolTemplateLocaleLengthRule(int maxLength) implements WeightedPoolTemplateRule {
    @Override
    public List<String> check(WeightedPoolTemplate item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
