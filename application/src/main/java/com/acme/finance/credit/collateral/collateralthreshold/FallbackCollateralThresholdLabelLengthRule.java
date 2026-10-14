package com.acme.finance.credit.collateral.collateralthreshold;

import java.util.ArrayList;
import java.util.List;

public record FallbackCollateralThresholdLabelLengthRule(int maxLength) implements FallbackCollateralThresholdRule {
    @Override
    public List<String> check(FallbackCollateralThreshold item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
