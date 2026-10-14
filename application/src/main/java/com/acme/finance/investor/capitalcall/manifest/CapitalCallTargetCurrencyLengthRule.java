package com.acme.finance.investor.capitalcall.manifest;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallTargetCurrencyLengthRule(int maxLength) implements CapitalCallTargetRule {
    @Override
    public List<String> check(CapitalCallTarget item) {
        int size = item.getCurrency().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("currency is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
