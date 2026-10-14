package com.acme.finance.leasing.renewal.variance;

import java.util.ArrayList;
import java.util.List;

public record LenientRenewalVarianceTitleLengthRule(int maxLength) implements LenientRenewalVarianceRule {
    @Override
    public List<String> check(LenientRenewalVariance item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
