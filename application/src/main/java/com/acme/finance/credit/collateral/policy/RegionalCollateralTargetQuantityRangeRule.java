package com.acme.finance.credit.collateral.policy;

import java.util.ArrayList;
import java.util.List;

public record RegionalCollateralTargetQuantityRangeRule(int min, int max) implements RegionalCollateralTargetRule {
    @Override
    public List<String> check(RegionalCollateralTarget item) {
        int value = item.getQuantity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("quantity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
