package com.acme.finance.leasing.remeasurement.mapping;

import java.util.ArrayList;
import java.util.List;

public record FallbackRemeasurementDigestCountryLengthRule(int maxLength) implements FallbackRemeasurementDigestRule {
    @Override
    public List<String> check(FallbackRemeasurementDigest item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
