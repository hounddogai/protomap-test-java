package com.acme.finance.spendctl.vendorspend.rollup;

import java.util.ArrayList;
import java.util.List;

public record TieredVendorSpendMilestoneRequiredSourceRule(String message) implements TieredVendorSpendMilestoneRule {
    @Override
    public List<String> check(TieredVendorSpendMilestone item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
