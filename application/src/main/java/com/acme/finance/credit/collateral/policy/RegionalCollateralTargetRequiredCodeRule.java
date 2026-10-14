package com.acme.finance.credit.collateral.policy;

import java.util.ArrayList;
import java.util.List;

public record RegionalCollateralTargetRequiredCodeRule(String message) implements RegionalCollateralTargetRule {
    @Override
    public List<String> check(RegionalCollateralTarget item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
