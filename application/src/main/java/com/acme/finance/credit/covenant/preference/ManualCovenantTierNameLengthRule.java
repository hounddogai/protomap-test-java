package com.acme.finance.credit.covenant.preference;

import java.util.ArrayList;
import java.util.List;

public record ManualCovenantTierNameLengthRule(int maxLength) implements ManualCovenantTierRule {
    @Override
    public List<String> check(ManualCovenantTier item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
