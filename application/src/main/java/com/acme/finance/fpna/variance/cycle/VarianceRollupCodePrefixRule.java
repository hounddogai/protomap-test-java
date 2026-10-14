package com.acme.finance.fpna.variance.cycle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record VarianceRollupCodePrefixRule(String prefix) implements VarianceRollupRule {
    @Override
    public List<String> check(VarianceRollup item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
