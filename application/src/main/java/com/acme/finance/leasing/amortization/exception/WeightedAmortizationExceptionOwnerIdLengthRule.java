package com.acme.finance.leasing.amortization.exception;

import java.util.ArrayList;
import java.util.List;

public record WeightedAmortizationExceptionOwnerIdLengthRule(
        int maxLength) implements WeightedAmortizationExceptionRule {
    @Override
    public List<String> check(WeightedAmortizationException item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
