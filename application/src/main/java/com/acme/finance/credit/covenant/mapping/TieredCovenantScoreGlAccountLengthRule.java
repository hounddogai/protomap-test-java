package com.acme.finance.credit.covenant.mapping;

import java.util.ArrayList;
import java.util.List;

public record TieredCovenantScoreGlAccountLengthRule(int maxLength) implements TieredCovenantScoreRule {
    @Override
    public List<String> check(TieredCovenantScore item) {
        int size = item.getGlAccount().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("gl account is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
