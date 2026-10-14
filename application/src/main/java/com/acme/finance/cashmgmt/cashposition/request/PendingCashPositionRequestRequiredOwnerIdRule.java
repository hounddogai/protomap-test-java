package com.acme.finance.cashmgmt.cashposition.request;

import java.util.ArrayList;
import java.util.List;

public record PendingCashPositionRequestRequiredOwnerIdRule(String message) implements PendingCashPositionRequestRule {
    @Override
    public List<String> check(PendingCashPositionRequest item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
