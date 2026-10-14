package com.acme.finance.credit.collateral.manifest;

import java.util.ArrayList;
import java.util.List;

public record CollateralVarianceRequiredLabelRule(String message) implements CollateralVarianceRule {
    @Override
    public List<String> check(CollateralVariance item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
