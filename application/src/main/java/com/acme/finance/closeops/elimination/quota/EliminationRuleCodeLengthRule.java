package com.acme.finance.closeops.elimination.quota;

import java.util.ArrayList;
import java.util.List;

public record EliminationRuleCodeLengthRule(int maxLength) implements EliminationRuleRule {
    @Override
    public List<String> check(EliminationRule item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
