package com.acme.finance.credit.collateral.estimate;

import java.util.ArrayList;
import java.util.List;

public record TieredCollateralTargetRequiredLabelRule(String message) implements TieredCollateralTargetRule {
    @Override
    public List<String> check(TieredCollateralTarget item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
