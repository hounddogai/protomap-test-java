package com.acme.finance.leasing.lease.preference;

import java.util.ArrayList;
import java.util.List;

public record LeaseRuleCodeLengthRule(int maxLength) implements LeaseRuleRule {
    @Override
    public List<String> check(LeaseRule item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
