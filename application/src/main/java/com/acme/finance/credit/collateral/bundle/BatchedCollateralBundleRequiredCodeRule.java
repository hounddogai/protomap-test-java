package com.acme.finance.credit.collateral.bundle;

import java.util.ArrayList;
import java.util.List;

public record BatchedCollateralBundleRequiredCodeRule(String message) implements BatchedCollateralBundleRule {
    @Override
    public List<String> check(BatchedCollateralBundle item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
