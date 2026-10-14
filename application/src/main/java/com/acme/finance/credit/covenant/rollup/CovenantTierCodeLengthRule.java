package com.acme.finance.credit.covenant.rollup;

import java.util.ArrayList;
import java.util.List;

public record CovenantTierCodeLengthRule(int maxLength) implements CovenantTierRule {
    @Override
    public List<String> check(CovenantTier item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
