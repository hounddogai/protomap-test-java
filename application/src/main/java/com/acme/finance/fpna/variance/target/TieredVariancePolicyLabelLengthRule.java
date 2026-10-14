package com.acme.finance.fpna.variance.target;

import java.util.ArrayList;
import java.util.List;

public record TieredVariancePolicyLabelLengthRule(int maxLength) implements TieredVariancePolicyRule {
    @Override
    public List<String> check(TieredVariancePolicy item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
