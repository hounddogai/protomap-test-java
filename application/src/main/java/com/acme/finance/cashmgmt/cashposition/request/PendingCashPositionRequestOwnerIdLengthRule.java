package com.acme.finance.cashmgmt.cashposition.request;

import java.util.ArrayList;
import java.util.List;

public record PendingCashPositionRequestOwnerIdLengthRule(int maxLength) implements PendingCashPositionRequestRule {
    @Override
    public List<String> check(PendingCashPositionRequest item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
