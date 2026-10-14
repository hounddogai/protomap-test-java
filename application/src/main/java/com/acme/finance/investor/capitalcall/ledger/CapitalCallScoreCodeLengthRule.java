package com.acme.finance.investor.capitalcall.ledger;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallScoreCodeLengthRule(int maxLength) implements CapitalCallScoreRule {
    @Override
    public List<String> check(CapitalCallScore item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
