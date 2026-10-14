package com.acme.finance.credit.limitbreach.bundle;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachPolicyPhoneLengthRule(int maxLength) implements LimitBreachPolicyRule {
    @Override
    public List<String> check(LimitBreachPolicy item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
