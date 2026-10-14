package com.acme.finance.credit.collateral.policy;

import java.util.ArrayList;
import java.util.List;

public record RegionalCollateralTargetRequiredNameRule(String message) implements RegionalCollateralTargetRule {
    @Override
    public List<String> check(RegionalCollateralTarget item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
