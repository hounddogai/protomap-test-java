package com.acme.finance.cashmgmt.cashposition.positionquota;

import java.util.ArrayList;
import java.util.List;

public record BatchedCashPositionRequestRequiredCurrencyRule(String message) implements BatchedCashPositionRequestRule {
    @Override
    public List<String> check(BatchedCashPositionRequest item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
