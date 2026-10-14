package com.acme.finance.spendctl.vendorspend.plan;

import java.util.ArrayList;
import java.util.List;

public record PrimaryVendorSpendMilestoneTimezoneLengthRule(int maxLength) implements PrimaryVendorSpendMilestoneRule {
    @Override
    public List<String> check(PrimaryVendorSpendMilestone item) {
        int size = item.getTimezone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("timezone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
