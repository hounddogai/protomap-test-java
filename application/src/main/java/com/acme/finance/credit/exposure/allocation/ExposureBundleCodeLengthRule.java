package com.acme.finance.credit.exposure.allocation;

import java.util.ArrayList;
import java.util.List;

public record ExposureBundleCodeLengthRule(int maxLength) implements ExposureBundleRule {
    @Override
    public List<String> check(ExposureBundle item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
