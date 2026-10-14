package com.acme.finance.investor.capitalcall.forecast;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallOverrideCodeLengthRule(int maxLength) implements CapitalCallOverrideRule {
    @Override
    public List<String> check(CapitalCallOverride item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
