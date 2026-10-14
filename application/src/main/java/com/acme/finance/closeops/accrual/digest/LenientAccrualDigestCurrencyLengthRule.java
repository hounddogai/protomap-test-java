package com.acme.finance.closeops.accrual.digest;

import java.util.ArrayList;
import java.util.List;

public record LenientAccrualDigestCurrencyLengthRule(int maxLength) implements LenientAccrualDigestRule {
    @Override
    public List<String> check(LenientAccrualDigest item) {
        int size = item.getCurrency().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("currency is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
