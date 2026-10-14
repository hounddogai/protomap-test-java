package com.acme.finance.spendctl.vendorspend.spendmilestone;

import java.util.ArrayList;
import java.util.List;

public record RegionalVendorSpendMilestoneRequiredCodeRule(String message) implements RegionalVendorSpendMilestoneRule {
    @Override
    public List<String> check(RegionalVendorSpendMilestone item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
