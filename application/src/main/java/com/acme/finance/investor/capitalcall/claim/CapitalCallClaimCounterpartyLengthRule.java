package com.acme.finance.investor.capitalcall.claim;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallClaimCounterpartyLengthRule(int maxLength) implements CapitalCallClaimRule {
    @Override
    public List<String> check(CapitalCallClaim item) {
        int size = item.getCounterparty().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("counterparty is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
