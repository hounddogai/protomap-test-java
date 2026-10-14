package com.acme.finance.credit.collateral.baseline;

import java.util.ArrayList;
import java.util.List;

public record CollateralBaselineRequiredLabelRule(String message) implements CollateralBaselineRule {
    @Override
    public List<String> check(CollateralBaseline item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
