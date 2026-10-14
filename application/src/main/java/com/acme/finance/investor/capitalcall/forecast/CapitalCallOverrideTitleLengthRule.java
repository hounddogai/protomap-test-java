package com.acme.finance.investor.capitalcall.forecast;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallOverrideTitleLengthRule(int maxLength) implements CapitalCallOverrideRule {
    @Override
    public List<String> check(CapitalCallOverride item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
