package com.acme.finance.cashmgmt.liquidity.mapping;

import java.util.ArrayList;
import java.util.List;

public record LiquidityAgreementLabelLengthRule(int maxLength) implements LiquidityAgreementRule {
    @Override
    public List<String> check(LiquidityAgreement item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
