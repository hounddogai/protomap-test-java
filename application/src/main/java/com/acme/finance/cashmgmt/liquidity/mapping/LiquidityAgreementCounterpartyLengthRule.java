package com.acme.finance.cashmgmt.liquidity.mapping;

import java.util.ArrayList;
import java.util.List;

public record LiquidityAgreementCounterpartyLengthRule(int maxLength) implements LiquidityAgreementRule {
    @Override
    public List<String> check(LiquidityAgreement item) {
        int size = item.getCounterparty().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("counterparty is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
