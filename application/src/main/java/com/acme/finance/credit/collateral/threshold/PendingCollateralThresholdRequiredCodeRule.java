package com.acme.finance.credit.collateral.threshold;

import java.util.ArrayList;
import java.util.List;

public record PendingCollateralThresholdRequiredCodeRule(String message) implements PendingCollateralThresholdRule {
    @Override
    public List<String> check(PendingCollateralThreshold item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
