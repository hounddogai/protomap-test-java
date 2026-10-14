package com.acme.finance.investor.nav.rule;

import java.util.ArrayList;
import java.util.List;

public record TieredNavRuleTitleLengthRule(int maxLength) implements TieredNavRuleRule {
    @Override
    public List<String> check(TieredNavRule item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
