package com.acme.finance.cashmgmt.cashposition.segment;

import java.util.ArrayList;
import java.util.List;

public record WeightedCashPositionDraftRequiredNameRule(String message) implements WeightedCashPositionDraftRule {
    @Override
    public List<String> check(WeightedCashPositionDraft item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
