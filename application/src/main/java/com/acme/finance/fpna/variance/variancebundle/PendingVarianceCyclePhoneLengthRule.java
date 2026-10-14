package com.acme.finance.fpna.variance.variancebundle;

import java.util.ArrayList;
import java.util.List;

public record PendingVarianceCyclePhoneLengthRule(int maxLength) implements PendingVarianceCycleRule {
    @Override
    public List<String> check(PendingVarianceCycle item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
