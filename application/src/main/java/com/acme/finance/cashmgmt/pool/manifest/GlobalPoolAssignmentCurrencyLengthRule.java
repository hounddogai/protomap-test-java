package com.acme.finance.cashmgmt.pool.manifest;

import java.util.ArrayList;
import java.util.List;

public record GlobalPoolAssignmentCurrencyLengthRule(int maxLength) implements GlobalPoolAssignmentRule {
    @Override
    public List<String> check(GlobalPoolAssignment item) {
        int size = item.getCurrency().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("currency is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
