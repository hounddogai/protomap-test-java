package com.acme.finance.spendctl.vendorspend.plan;

import java.util.ArrayList;
import java.util.List;

public record PrimaryVendorSpendMilestoneRequiredTimezoneRule(
        String message) implements PrimaryVendorSpendMilestoneRule {
    @Override
    public List<String> check(PrimaryVendorSpendMilestone item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
