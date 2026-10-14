package com.acme.finance.fpna.variance.baseline;

import java.util.ArrayList;
import java.util.List;

public record VarianceBaselineCodeLengthRule(int maxLength) implements VarianceBaselineRule {
    @Override
    public List<String> check(VarianceBaseline item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
