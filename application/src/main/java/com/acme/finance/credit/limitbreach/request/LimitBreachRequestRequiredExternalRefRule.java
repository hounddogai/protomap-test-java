package com.acme.finance.credit.limitbreach.request;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachRequestRequiredExternalRefRule(String message) implements LimitBreachRequestRule {
    @Override
    public List<String> check(LimitBreachRequest item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
