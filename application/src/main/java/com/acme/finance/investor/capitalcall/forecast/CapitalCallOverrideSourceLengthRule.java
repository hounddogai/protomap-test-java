package com.acme.finance.investor.capitalcall.forecast;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallOverrideSourceLengthRule(int maxLength) implements CapitalCallOverrideRule {
    @Override
    public List<String> check(CapitalCallOverride item) {
        int size = item.getSource().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("source is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
