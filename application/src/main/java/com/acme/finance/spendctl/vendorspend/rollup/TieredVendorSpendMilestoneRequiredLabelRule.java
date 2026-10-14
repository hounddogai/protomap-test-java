package com.acme.finance.spendctl.vendorspend.rollup;

import java.util.ArrayList;
import java.util.List;

public record TieredVendorSpendMilestoneRequiredLabelRule(String message) implements TieredVendorSpendMilestoneRule {
    @Override
    public List<String> check(TieredVendorSpendMilestone item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
