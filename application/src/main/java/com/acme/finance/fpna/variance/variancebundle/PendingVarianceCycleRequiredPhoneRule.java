package com.acme.finance.fpna.variance.variancebundle;

import java.util.ArrayList;
import java.util.List;

public record PendingVarianceCycleRequiredPhoneRule(String message) implements PendingVarianceCycleRule {
    @Override
    public List<String> check(PendingVarianceCycle item) {
        if ("".equals(item.getPhone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
