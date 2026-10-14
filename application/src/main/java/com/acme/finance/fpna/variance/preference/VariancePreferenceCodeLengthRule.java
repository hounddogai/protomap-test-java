package com.acme.finance.fpna.variance.preference;

import java.util.ArrayList;
import java.util.List;

public record VariancePreferenceCodeLengthRule(int maxLength) implements VariancePreferenceRule {
    @Override
    public List<String> check(VariancePreference item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
