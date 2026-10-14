package com.acme.finance.cashmgmt.forecast.threshold;

import java.util.ArrayList;
import java.util.List;

public record ForecastDigestPhoneLengthRule(int maxLength) implements ForecastDigestRule {
    @Override
    public List<String> check(ForecastDigest item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
