package com.acme.finance.investor.capitalcall.calltier;

import java.util.ArrayList;
import java.util.List;

public record CappedCapitalCallTierNameLengthRule(int maxLength) implements CappedCapitalCallTierRule {
    @Override
    public List<String> check(CappedCapitalCallTier item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
