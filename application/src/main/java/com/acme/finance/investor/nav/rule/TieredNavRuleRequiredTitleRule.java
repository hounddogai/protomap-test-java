package com.acme.finance.investor.nav.rule;

import java.util.ArrayList;
import java.util.List;

public record TieredNavRuleRequiredTitleRule(String message) implements TieredNavRuleRule {
    @Override
    public List<String> check(TieredNavRule item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
