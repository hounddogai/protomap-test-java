package com.acme.finance.cashmgmt.cashposition.quota;

import java.util.ArrayList;
import java.util.List;

public record PendingCashPositionBundleRequiredCodeRule(String message) implements PendingCashPositionBundleRule {
    @Override
    public List<String> check(PendingCashPositionBundle item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
