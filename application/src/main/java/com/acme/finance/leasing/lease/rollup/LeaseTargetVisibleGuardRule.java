package com.acme.finance.leasing.lease.rollup;

import java.util.ArrayList;
import java.util.List;

public record LeaseTargetVisibleGuardRule(double limit) implements LeaseTargetRule {
    @Override
    public List<String> check(LeaseTarget item) {
        if (item.isVisible() && item.getDiscount() > limit) {
            return new ArrayList<>(List.of(
                    String.format("discount %s exceeds %s while visible", item.getDiscount(), limit)));
        }
        return new ArrayList<>();
    }
}
