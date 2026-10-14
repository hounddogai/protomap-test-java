package com.acme.finance.spendctl.vendorspend.spendvariance;

import java.util.ArrayList;
import java.util.List;

public record RollingVendorSpendVarianceActiveGuardRule(double limit) implements RollingVendorSpendVarianceRule {
    @Override
    public List<String> check(RollingVendorSpendVariance item) {
        if (item.isActive() && item.getMaximum() > limit) {
            return new ArrayList<>(List.of(
                    String.format("maximum %s exceeds %s while active", item.getMaximum(), limit)));
        }
        return new ArrayList<>();
    }
}
