package com.acme.finance.credit.covenant.metric;

import java.util.ArrayList;
import java.util.List;

public record CovenantRuleTitleLengthRule(int maxLength) implements CovenantRuleRule {
    @Override
    public List<String> check(CovenantRule item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
