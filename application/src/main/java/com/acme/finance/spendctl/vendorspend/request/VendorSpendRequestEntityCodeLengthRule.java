package com.acme.finance.spendctl.vendorspend.request;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendRequestEntityCodeLengthRule(int maxLength) implements VendorSpendRequestRule {
    @Override
    public List<String> check(VendorSpendRequest item) {
        int size = item.getEntityCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("entity code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
