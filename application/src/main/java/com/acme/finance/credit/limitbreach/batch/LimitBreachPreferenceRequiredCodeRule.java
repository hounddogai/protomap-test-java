package com.acme.finance.credit.limitbreach.batch;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachPreferenceRequiredCodeRule(String message) implements LimitBreachPreferenceRule {
    @Override
    public List<String> check(LimitBreachPreference item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
