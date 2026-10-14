package com.acme.finance.cashmgmt.cashposition.request;

import java.util.ArrayList;
import java.util.List;

public record CashPositionTargetRequiredEntityCodeRule(String message) implements CashPositionTargetRule {
    @Override
    public List<String> check(CashPositionTarget item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
