package com.acme.finance.spendctl.vendorspend.plan;

import java.util.ArrayList;
import java.util.List;

public record PrimaryVendorSpendMilestoneCodeLengthRule(int maxLength) implements PrimaryVendorSpendMilestoneRule {
    @Override
    public List<String> check(PrimaryVendorSpendMilestone item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
