package com.acme.finance.cashmgmt.cashposition.exception;

import java.util.ArrayList;
import java.util.List;

public record BatchedCashPositionOverrideRequiredCodeRule(String message) implements BatchedCashPositionOverrideRule {
    @Override
    public List<String> check(BatchedCashPositionOverride item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
