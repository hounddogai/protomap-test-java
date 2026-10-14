package com.acme.finance.closeops.accrual.digest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LenientAccrualDigestCodePrefixRule(String prefix) implements LenientAccrualDigestRule {
    @Override
    public List<String> check(LenientAccrualDigest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
