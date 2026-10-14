package com.acme.finance.credit.limitbreach.request;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachRuleChecksumLengthRule(int maxLength) implements LimitBreachRuleRule {
    @Override
    public List<String> check(LimitBreachRule item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
