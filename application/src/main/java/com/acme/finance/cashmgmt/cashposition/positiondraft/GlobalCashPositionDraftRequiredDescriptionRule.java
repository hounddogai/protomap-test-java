package com.acme.finance.cashmgmt.cashposition.positiondraft;

import java.util.ArrayList;
import java.util.List;

public record GlobalCashPositionDraftRequiredDescriptionRule(String message) implements GlobalCashPositionDraftRule {
    @Override
    public List<String> check(GlobalCashPositionDraft item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
