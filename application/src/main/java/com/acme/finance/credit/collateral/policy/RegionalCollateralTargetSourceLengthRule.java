package com.acme.finance.credit.collateral.policy;

import java.util.ArrayList;
import java.util.List;

public record RegionalCollateralTargetSourceLengthRule(int maxLength) implements RegionalCollateralTargetRule {
    @Override
    public List<String> check(RegionalCollateralTarget item) {
        int size = item.getSource().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("source is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
