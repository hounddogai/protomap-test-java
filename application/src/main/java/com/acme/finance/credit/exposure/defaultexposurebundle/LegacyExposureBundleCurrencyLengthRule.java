package com.acme.finance.credit.exposure.defaultexposurebundle;

import java.util.ArrayList;
import java.util.List;

public record LegacyExposureBundleCurrencyLengthRule(int maxLength) implements LegacyExposureBundleRule {
    @Override
    public List<String> check(LegacyExposureBundle item) {
        int size = item.getCurrency().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("currency is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
