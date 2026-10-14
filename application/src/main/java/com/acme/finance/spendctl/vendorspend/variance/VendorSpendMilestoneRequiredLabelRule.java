package com.acme.finance.spendctl.vendorspend.variance;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendMilestoneRequiredLabelRule(String message) implements VendorSpendMilestoneRule {
    @Override
    public List<String> check(VendorSpendMilestone item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
