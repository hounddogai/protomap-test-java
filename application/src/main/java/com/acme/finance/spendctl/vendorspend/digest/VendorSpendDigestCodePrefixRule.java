package com.acme.finance.spendctl.vendorspend.digest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record VendorSpendDigestCodePrefixRule(String prefix) implements VendorSpendDigestRule {
    @Override
    public List<String> check(VendorSpendDigest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
