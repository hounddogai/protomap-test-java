package com.acme.finance.credit.exposure.exposurebundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AdaptiveExposureBundleCodePrefixRule(String prefix) implements AdaptiveExposureBundleRule {
    @Override
    public List<String> check(AdaptiveExposureBundle item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
