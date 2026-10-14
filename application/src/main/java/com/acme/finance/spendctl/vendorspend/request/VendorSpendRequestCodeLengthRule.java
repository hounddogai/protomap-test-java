package com.acme.finance.spendctl.vendorspend.request;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendRequestCodeLengthRule(int maxLength) implements VendorSpendRequestRule {
    @Override
    public List<String> check(VendorSpendRequest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
