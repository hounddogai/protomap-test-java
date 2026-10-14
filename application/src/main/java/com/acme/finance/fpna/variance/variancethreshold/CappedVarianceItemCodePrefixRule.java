package com.acme.finance.fpna.variance.variancethreshold;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CappedVarianceItemCodePrefixRule(String prefix) implements CappedVarianceItemRule {
    @Override
    public List<String> check(CappedVarianceItem item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
