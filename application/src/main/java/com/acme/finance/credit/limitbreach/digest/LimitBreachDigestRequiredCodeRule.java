package com.acme.finance.credit.limitbreach.digest;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachDigestRequiredCodeRule(String message) implements LimitBreachDigestRule {
    @Override
    public List<String> check(LimitBreachDigest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
