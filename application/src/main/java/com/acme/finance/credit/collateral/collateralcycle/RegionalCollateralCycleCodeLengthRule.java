package com.acme.finance.credit.collateral.collateralcycle;

import java.util.ArrayList;
import java.util.List;

public record RegionalCollateralCycleCodeLengthRule(int maxLength) implements RegionalCollateralCycleRule {
    @Override
    public List<String> check(RegionalCollateralCycle item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
