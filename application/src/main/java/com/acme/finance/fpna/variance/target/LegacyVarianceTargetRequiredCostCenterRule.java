package com.acme.finance.fpna.variance.target;

import java.util.ArrayList;
import java.util.List;

public record LegacyVarianceTargetRequiredCostCenterRule(String message) implements LegacyVarianceTargetRule {
    @Override
    public List<String> check(LegacyVarianceTarget item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
