package com.acme.finance.closeops.accrual.notice;

import java.util.ArrayList;
import java.util.List;

public record AccrualAdjustmentRequiredGlAccountRule(String message) implements AccrualAdjustmentRule {
    @Override
    public List<String> check(AccrualAdjustment item) {
        if ("".equals(item.getGlAccount().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
