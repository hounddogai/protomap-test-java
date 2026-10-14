package com.acme.finance.leasing.amortization.exception;

import java.util.ArrayList;
import java.util.List;

public record WeightedAmortizationExceptionRequiredOwnerIdRule(
        String message) implements WeightedAmortizationExceptionRule {
    @Override
    public List<String> check(WeightedAmortizationException item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
