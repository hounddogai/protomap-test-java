package com.acme.finance.credit.collateral.collateralestimate;

import java.util.ArrayList;
import java.util.List;

public record FallbackCollateralEstimateRequiredCodeRule(String message) implements FallbackCollateralEstimateRule {
    @Override
    public List<String> check(FallbackCollateralEstimate item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
