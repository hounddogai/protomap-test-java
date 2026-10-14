package com.acme.finance.cashmgmt.cashposition.request;

import java.util.ArrayList;
import java.util.List;

public record PendingCashPositionRequestNameLengthRule(int maxLength) implements PendingCashPositionRequestRule {
    @Override
    public List<String> check(PendingCashPositionRequest item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
