package com.acme.finance.spendctl.vendorspend.plan;

import java.util.ArrayList;
import java.util.List;

public record PrimaryVendorSpendMilestoneTitleLengthRule(int maxLength) implements PrimaryVendorSpendMilestoneRule {
    @Override
    public List<String> check(PrimaryVendorSpendMilestone item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
