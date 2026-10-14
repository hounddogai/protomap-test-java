package com.acme.finance.credit.limitbreach.request;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachRequestLabelLengthRule(int maxLength) implements LimitBreachRequestRule {
    @Override
    public List<String> check(LimitBreachRequest item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
