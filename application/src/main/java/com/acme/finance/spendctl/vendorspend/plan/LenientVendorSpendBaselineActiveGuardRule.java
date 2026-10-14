package com.acme.finance.spendctl.vendorspend.plan;

import java.util.ArrayList;
import java.util.List;

public record LenientVendorSpendBaselineActiveGuardRule(double limit) implements LenientVendorSpendBaselineRule {
    @Override
    public List<String> check(LenientVendorSpendBaseline item) {
        if (item.isActive() && item.getInterestRate() > limit) {
            return new ArrayList<>(List.of(
                    String.format("interest rate %s exceeds %s while active", item.getInterestRate(), limit)));
        }
        return new ArrayList<>();
    }
}
