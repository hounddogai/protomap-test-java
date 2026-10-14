package com.acme.finance.closeops.accrual.notice;

import java.util.ArrayList;
import java.util.List;

public record AccrualAdjustmentRequiredCodeRule(String message) implements AccrualAdjustmentRule {
    @Override
    public List<String> check(AccrualAdjustment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
