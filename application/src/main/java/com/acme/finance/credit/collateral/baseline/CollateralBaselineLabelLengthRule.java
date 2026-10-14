package com.acme.finance.credit.collateral.baseline;

import java.util.ArrayList;
import java.util.List;

public record CollateralBaselineLabelLengthRule(int maxLength) implements CollateralBaselineRule {
    @Override
    public List<String> check(CollateralBaseline item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
