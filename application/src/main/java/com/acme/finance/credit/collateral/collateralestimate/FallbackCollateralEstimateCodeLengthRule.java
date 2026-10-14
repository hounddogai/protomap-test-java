package com.acme.finance.credit.collateral.collateralestimate;

import java.util.ArrayList;
import java.util.List;

public record FallbackCollateralEstimateCodeLengthRule(int maxLength) implements FallbackCollateralEstimateRule {
    @Override
    public List<String> check(FallbackCollateralEstimate item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
