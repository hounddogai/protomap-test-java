package com.acme.finance.spendctl.vendorspend.rollup;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendOverrideRequiredSourceRule(String message) implements VendorSpendOverrideRule {
    @Override
    public List<String> check(VendorSpendOverride item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
