package com.acme.finance.spendctl.vendorspend.spendmilestone;

import java.util.ArrayList;
import java.util.List;

public record RegionalVendorSpendMilestoneCodeLengthRule(int maxLength) implements RegionalVendorSpendMilestoneRule {
    @Override
    public List<String> check(RegionalVendorSpendMilestone item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
