package com.acme.finance.cashmgmt.cashposition.audit;

import java.util.ArrayList;
import java.util.List;

public record CashPositionRollupRequiredLocaleRule(String message) implements CashPositionRollupRule {
    @Override
    public List<String> check(CashPositionRollup item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
