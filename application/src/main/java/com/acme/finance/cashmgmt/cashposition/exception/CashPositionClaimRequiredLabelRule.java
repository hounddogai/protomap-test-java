package com.acme.finance.cashmgmt.cashposition.exception;

import java.util.ArrayList;
import java.util.List;

public record CashPositionClaimRequiredLabelRule(String message) implements CashPositionClaimRule {
    @Override
    public List<String> check(CashPositionClaim item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
