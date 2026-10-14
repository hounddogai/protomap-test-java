package com.acme.finance.fpna.variance.bundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record VarianceCycleCodePrefixRule(String prefix) implements VarianceCycleRule {
    @Override
    public List<String> check(VarianceCycle item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
