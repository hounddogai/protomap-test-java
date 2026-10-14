package com.acme.finance.credit.limitbreach.metric;

import java.util.ArrayList;
import java.util.List;

public record ManualLimitBreachGroupRequiredCodeRule(String message) implements ManualLimitBreachGroupRule {
    @Override
    public List<String> check(ManualLimitBreachGroup item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
