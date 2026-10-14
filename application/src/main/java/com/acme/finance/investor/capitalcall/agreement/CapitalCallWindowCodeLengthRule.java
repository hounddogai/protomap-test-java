package com.acme.finance.investor.capitalcall.agreement;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallWindowCodeLengthRule(int maxLength) implements CapitalCallWindowRule {
    @Override
    public List<String> check(CapitalCallWindow item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
