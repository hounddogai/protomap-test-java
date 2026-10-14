package com.acme.finance.credit.collateral.baseline;

import java.util.ArrayList;
import java.util.List;

public record CollateralCycleRequiredNameRule(String message) implements CollateralCycleRule {
    @Override
    public List<String> check(CollateralCycle item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
