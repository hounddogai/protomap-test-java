package com.acme.finance.fpna.variance.profile;

import java.util.ArrayList;
import java.util.List;

public record LegacyVarianceProfileCodeLengthRule(int maxLength) implements LegacyVarianceProfileRule {
    @Override
    public List<String> check(LegacyVarianceProfile item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
