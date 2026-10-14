package com.acme.finance.credit.exposure.exposurebundle;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveExposureBundleTitleLengthRule(int maxLength) implements AdaptiveExposureBundleRule {
    @Override
    public List<String> check(AdaptiveExposureBundle item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
