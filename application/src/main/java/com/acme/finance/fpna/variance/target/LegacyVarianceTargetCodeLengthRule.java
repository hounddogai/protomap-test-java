package com.acme.finance.fpna.variance.target;

import java.util.ArrayList;
import java.util.List;

public record LegacyVarianceTargetCodeLengthRule(int maxLength) implements LegacyVarianceTargetRule {
    @Override
    public List<String> check(LegacyVarianceTarget item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
