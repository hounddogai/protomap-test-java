package com.acme.finance.spendctl.spendlimit.digest;

import java.util.ArrayList;
import java.util.List;

public record FallbackSpendLimitDigestCountryLengthRule(int maxLength) implements FallbackSpendLimitDigestRule {
    @Override
    public List<String> check(FallbackSpendLimitDigest item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
