package com.acme.finance.spendctl.vendorspend.milestone;

import java.util.ArrayList;
import java.util.List;

public record LenientVendorSpendMilestoneUnitLengthRule(int maxLength) implements LenientVendorSpendMilestoneRule {
    @Override
    public List<String> check(LenientVendorSpendMilestone item) {
        int size = item.getUnit().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("unit is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
