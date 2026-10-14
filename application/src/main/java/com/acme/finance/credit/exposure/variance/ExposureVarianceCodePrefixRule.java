package com.acme.finance.credit.exposure.variance;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ExposureVarianceCodePrefixRule(String prefix) implements ExposureVarianceRule {
    @Override
    public List<String> check(ExposureVariance item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
