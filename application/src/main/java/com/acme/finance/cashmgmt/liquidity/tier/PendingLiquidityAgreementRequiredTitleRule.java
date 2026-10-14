package com.acme.finance.cashmgmt.liquidity.tier;

import java.util.ArrayList;
import java.util.List;

public record PendingLiquidityAgreementRequiredTitleRule(String message) implements PendingLiquidityAgreementRule {
    @Override
    public List<String> check(PendingLiquidityAgreement item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
