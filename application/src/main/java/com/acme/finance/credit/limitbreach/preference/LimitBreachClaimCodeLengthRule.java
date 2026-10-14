package com.acme.finance.credit.limitbreach.preference;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachClaimCodeLengthRule(int maxLength) implements LimitBreachClaimRule {
    @Override
    public List<String> check(LimitBreachClaim item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
