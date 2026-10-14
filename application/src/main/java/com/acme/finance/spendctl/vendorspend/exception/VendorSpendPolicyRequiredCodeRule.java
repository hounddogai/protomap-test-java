package com.acme.finance.spendctl.vendorspend.exception;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendPolicyRequiredCodeRule(String message) implements VendorSpendPolicyRule {
    @Override
    public List<String> check(VendorSpendPolicy item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
