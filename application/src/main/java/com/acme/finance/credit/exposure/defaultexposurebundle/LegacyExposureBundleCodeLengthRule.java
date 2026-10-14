package com.acme.finance.credit.exposure.defaultexposurebundle;

import java.util.ArrayList;
import java.util.List;

public record LegacyExposureBundleCodeLengthRule(int maxLength) implements LegacyExposureBundleRule {
    @Override
    public List<String> check(LegacyExposureBundle item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
