package com.acme.finance.credit.exposure.segment;

import java.util.ArrayList;
import java.util.List;

public record BatchedExposureBundleCodeLengthRule(int maxLength) implements BatchedExposureBundleRule {
    @Override
    public List<String> check(BatchedExposureBundle item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
