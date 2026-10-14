package com.acme.finance.spendctl.vendorspend.reservation;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendMappingRequiredNameRule(String message) implements VendorSpendMappingRule {
    @Override
    public List<String> check(VendorSpendMapping item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
