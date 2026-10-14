package com.acme.finance.spendctl.vendorspend.exception;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendExceptionNameLengthRule(int maxLength) implements VendorSpendExceptionRule {
    @Override
    public List<String> check(VendorSpendException item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
