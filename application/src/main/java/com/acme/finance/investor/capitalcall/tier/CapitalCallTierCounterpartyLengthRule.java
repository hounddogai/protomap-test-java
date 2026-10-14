package com.acme.finance.investor.capitalcall.tier;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallTierCounterpartyLengthRule(int maxLength) implements CapitalCallTierRule {
    @Override
    public List<String> check(CapitalCallTier item) {
        int size = item.getCounterparty().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("counterparty is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
