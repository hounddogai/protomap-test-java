package com.acme.finance.spendctl.vendorspend.reservation;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendMappingRequiredLabelRule(String message) implements VendorSpendMappingRule {
    @Override
    public List<String> check(VendorSpendMapping item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
