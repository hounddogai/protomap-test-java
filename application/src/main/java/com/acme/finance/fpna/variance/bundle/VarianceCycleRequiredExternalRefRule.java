package com.acme.finance.fpna.variance.bundle;

import java.util.ArrayList;
import java.util.List;

public record VarianceCycleRequiredExternalRefRule(String message) implements VarianceCycleRule {
    @Override
    public List<String> check(VarianceCycle item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
