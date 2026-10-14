package com.acme.finance.spendctl.vendorspend.summary;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendAssignmentRequiredUnitRule(String message) implements VendorSpendAssignmentRule {
    @Override
    public List<String> check(VendorSpendAssignment item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
