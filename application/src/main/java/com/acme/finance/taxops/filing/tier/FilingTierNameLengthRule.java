package com.acme.finance.taxops.filing.tier;

import java.util.ArrayList;
import java.util.List;

public record FilingTierNameLengthRule(int maxLength) implements FilingTierRule {
    @Override
    public List<String> check(FilingTier item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
