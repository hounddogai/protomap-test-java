package com.acme.finance.credit.collateral.assignment;

import java.util.ArrayList;
import java.util.List;

public record CollateralMappingRequiredUnitRule(String message) implements CollateralMappingRule {
    @Override
    public List<String> check(CollateralMapping item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
