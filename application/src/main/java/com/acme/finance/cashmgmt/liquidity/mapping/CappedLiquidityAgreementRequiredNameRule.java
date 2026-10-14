package com.acme.finance.cashmgmt.liquidity.mapping;

import java.util.ArrayList;
import java.util.List;

public record CappedLiquidityAgreementRequiredNameRule(String message) implements CappedLiquidityAgreementRule {
    @Override
    public List<String> check(CappedLiquidityAgreement item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
