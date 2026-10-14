package com.acme.finance.leasing.renewal.exception;

import java.util.ArrayList;
import java.util.List;

public record BatchedRenewalRulePhoneLengthRule(int maxLength) implements BatchedRenewalRuleRule {
    @Override
    public List<String> check(BatchedRenewalRule item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
