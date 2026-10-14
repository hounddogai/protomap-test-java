package com.acme.finance.fpna.variance.template;

import java.util.ArrayList;
import java.util.List;

public record VarianceOverrideTitleLengthRule(int maxLength) implements VarianceOverrideRule {
    @Override
    public List<String> check(VarianceOverride item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
