package com.acme.finance.closeops.accrual.policy;

import java.util.ArrayList;
import java.util.List;

public record AccrualMappingRequiredCodeRule(String message) implements AccrualMappingRule {
    @Override
    public List<String> check(AccrualMapping item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
