package com.acme.finance.spendctl.vendorspend.adjustment;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendAdjustmentCodeLengthRule(int maxLength) implements VendorSpendAdjustmentRule {
    @Override
    public List<String> check(VendorSpendAdjustment item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
