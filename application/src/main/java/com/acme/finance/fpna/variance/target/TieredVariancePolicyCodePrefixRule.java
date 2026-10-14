package com.acme.finance.fpna.variance.target;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record TieredVariancePolicyCodePrefixRule(String prefix) implements TieredVariancePolicyRule {
    @Override
    public List<String> check(TieredVariancePolicy item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
