package com.acme.finance.spendctl.vendorspend.milestone;

import java.util.ArrayList;
import java.util.List;

public record LenientVendorSpendMilestoneRequiredUnitRule(String message) implements LenientVendorSpendMilestoneRule {
    @Override
    public List<String> check(LenientVendorSpendMilestone item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
