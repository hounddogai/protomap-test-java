package com.acme.finance.spendctl.vendorspend.digest;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendDigestLabelLengthRule(int maxLength) implements VendorSpendDigestRule {
    @Override
    public List<String> check(VendorSpendDigest item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
