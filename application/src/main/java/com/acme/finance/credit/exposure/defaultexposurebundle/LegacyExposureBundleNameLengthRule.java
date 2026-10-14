package com.acme.finance.credit.exposure.defaultexposurebundle;

import java.util.ArrayList;
import java.util.List;

public record LegacyExposureBundleNameLengthRule(int maxLength) implements LegacyExposureBundleRule {
    @Override
    public List<String> check(LegacyExposureBundle item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
