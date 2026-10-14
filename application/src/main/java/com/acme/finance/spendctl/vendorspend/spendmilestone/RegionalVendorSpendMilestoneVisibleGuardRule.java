package com.acme.finance.spendctl.vendorspend.spendmilestone;

import java.util.ArrayList;
import java.util.List;

public record RegionalVendorSpendMilestoneVisibleGuardRule(int limit) implements RegionalVendorSpendMilestoneRule {
    @Override
    public List<String> check(RegionalVendorSpendMilestone item) {
        if (item.isVisible() && item.getCapacity() > limit) {
            return new ArrayList<>(List.of(
                    String.format("capacity %s exceeds %s while visible", item.getCapacity(), limit)));
        }
        return new ArrayList<>();
    }
}
