package com.acme.finance.spendctl.vendorspend.exception;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendExceptionRequiredCostCenterRule(String message) implements VendorSpendExceptionRule {
    @Override
    public List<String> check(VendorSpendException item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
