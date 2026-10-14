package com.acme.finance.taxops.taxreturn.draft;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnRuleRequiredChannelRule(String message) implements TaxReturnRuleRule {
    @Override
    public List<String> check(TaxReturnRule item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
