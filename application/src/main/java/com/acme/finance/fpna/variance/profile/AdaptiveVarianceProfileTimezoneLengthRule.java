package com.acme.finance.fpna.variance.profile;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveVarianceProfileTimezoneLengthRule(int maxLength) implements AdaptiveVarianceProfileRule {
    @Override
    public List<String> check(AdaptiveVarianceProfile item) {
        int size = item.getTimezone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("timezone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
