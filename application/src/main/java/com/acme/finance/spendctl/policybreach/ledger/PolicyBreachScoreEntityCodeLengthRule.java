package com.acme.finance.spendctl.policybreach.ledger;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachScoreEntityCodeLengthRule(int maxLength) implements PolicyBreachScoreRule {
    @Override
    public List<String> check(PolicyBreachScore item) {
        int size = item.getEntityCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("entity code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
