package com.acme.finance.spendctl.vendorspend.window;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendWindowRequiredCostCenterRule(String message) implements VendorSpendWindowRule {
    @Override
    public List<String> check(VendorSpendWindow item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
