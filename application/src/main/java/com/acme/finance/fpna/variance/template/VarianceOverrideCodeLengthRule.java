package com.acme.finance.fpna.variance.template;

import java.util.ArrayList;
import java.util.List;

public record VarianceOverrideCodeLengthRule(int maxLength) implements VarianceOverrideRule {
    @Override
    public List<String> check(VarianceOverride item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
