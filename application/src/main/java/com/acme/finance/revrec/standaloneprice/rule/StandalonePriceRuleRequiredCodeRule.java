package com.acme.finance.revrec.standaloneprice.rule;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceRuleRequiredCodeRule(String message) implements StandalonePriceRuleRule {
    @Override
    public List<String> check(StandalonePriceRule item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
