package com.acme.finance.spendctl.vendorspend.bundle;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendProfileRequiredCurrencyRule(String message) implements VendorSpendProfileRule {
    @Override
    public List<String> check(VendorSpendProfile item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
