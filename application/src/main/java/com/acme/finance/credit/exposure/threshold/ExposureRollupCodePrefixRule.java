package com.acme.finance.credit.exposure.threshold;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ExposureRollupCodePrefixRule(String prefix) implements ExposureRollupRule {
    @Override
    public List<String> check(ExposureRollup item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
