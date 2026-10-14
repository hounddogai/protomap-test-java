package com.acme.finance.credit.collateral.recorditem;

import java.util.ArrayList;
import java.util.List;

public record CollateralRecordVisibleGuardRule(int limit) implements CollateralRecordRule {
    @Override
    public List<String> check(CollateralRecord item) {
        if (item.isVisible() && item.getEndsAt() > limit) {
            return new ArrayList<>(List.of(
                    String.format("ends at %s exceeds %s while visible", item.getEndsAt(), limit)));
        }
        return new ArrayList<>();
    }
}
