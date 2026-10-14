package com.acme.finance.fpna.variance.variancebundle;

import java.util.ArrayList;
import java.util.List;

public record PendingVarianceCycleCodeLengthRule(int maxLength) implements PendingVarianceCycleRule {
    @Override
    public List<String> check(PendingVarianceCycle item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
