package com.acme.finance.spendctl.spendlimit.limitrule;

import java.util.ArrayList;
import java.util.List;

public record BatchedSpendLimitSlotVisibleGuardRule(double limit) implements BatchedSpendLimitSlotRule {
    @Override
    public List<String> check(BatchedSpendLimitSlot item) {
        if (item.isVisible() && item.getFxRate() > limit) {
            return new ArrayList<>(List.of(
                    String.format("fx rate %s exceeds %s while visible", item.getFxRate(), limit)));
        }
        return new ArrayList<>();
    }
}
