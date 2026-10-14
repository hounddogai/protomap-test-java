package com.acme.finance.cashmgmt.cashposition.exception;

import java.util.ArrayList;
import java.util.List;

public record BatchedCashPositionOverrideCounterpartyLengthRule(
        int maxLength) implements BatchedCashPositionOverrideRule {
    @Override
    public List<String> check(BatchedCashPositionOverride item) {
        int size = item.getCounterparty().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("counterparty is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
