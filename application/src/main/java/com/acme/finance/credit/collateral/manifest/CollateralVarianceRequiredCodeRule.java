package com.acme.finance.credit.collateral.manifest;

import java.util.ArrayList;
import java.util.List;

public record CollateralVarianceRequiredCodeRule(String message) implements CollateralVarianceRule {
    @Override
    public List<String> check(CollateralVariance item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
