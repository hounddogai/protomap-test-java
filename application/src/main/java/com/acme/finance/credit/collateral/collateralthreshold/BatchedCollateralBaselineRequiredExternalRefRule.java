package com.acme.finance.credit.collateral.collateralthreshold;

import java.util.ArrayList;
import java.util.List;

public record BatchedCollateralBaselineRequiredExternalRefRule(
        String message) implements BatchedCollateralBaselineRule {
    @Override
    public List<String> check(BatchedCollateralBaseline item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
