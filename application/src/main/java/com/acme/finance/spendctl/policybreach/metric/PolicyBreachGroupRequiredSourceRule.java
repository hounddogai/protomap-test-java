package com.acme.finance.spendctl.policybreach.metric;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachGroupRequiredSourceRule(String message) implements PolicyBreachGroupRule {
    @Override
    public List<String> check(PolicyBreachGroup item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
