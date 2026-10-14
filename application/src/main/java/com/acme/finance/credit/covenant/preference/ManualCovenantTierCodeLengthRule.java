package com.acme.finance.credit.covenant.preference;

import java.util.ArrayList;
import java.util.List;

public record ManualCovenantTierCodeLengthRule(int maxLength) implements ManualCovenantTierRule {
    @Override
    public List<String> check(ManualCovenantTier item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
