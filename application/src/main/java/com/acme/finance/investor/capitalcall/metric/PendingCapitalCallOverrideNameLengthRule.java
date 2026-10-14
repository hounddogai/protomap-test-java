package com.acme.finance.investor.capitalcall.metric;

import java.util.ArrayList;
import java.util.List;

public record PendingCapitalCallOverrideNameLengthRule(int maxLength) implements PendingCapitalCallOverrideRule {
    @Override
    public List<String> check(PendingCapitalCallOverride item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
