package com.acme.finance.spendctl.vendorspend.budget;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendGroupRequiredDescriptionRule(String message) implements VendorSpendGroupRule {
    @Override
    public List<String> check(VendorSpendGroup item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
