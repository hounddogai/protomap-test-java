package com.acme.finance.credit.collateral.recorditem;

import java.util.ArrayList;
import java.util.List;

public record CollateralThresholdRequiredTitleRule(String message) implements CollateralThresholdRule {
    @Override
    public List<String> check(CollateralThreshold item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
