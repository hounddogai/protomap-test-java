package com.acme.finance.credit.exposure.threshold;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ExposureThresholdCodePrefixRule(String prefix) implements ExposureThresholdRule {
    @Override
    public List<String> check(ExposureThreshold item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
