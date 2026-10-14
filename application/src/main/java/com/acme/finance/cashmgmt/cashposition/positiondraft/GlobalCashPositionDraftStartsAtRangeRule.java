package com.acme.finance.cashmgmt.cashposition.positiondraft;

import java.util.ArrayList;
import java.util.List;

public record GlobalCashPositionDraftStartsAtRangeRule(int min, int max) implements GlobalCashPositionDraftRule {
    @Override
    public List<String> check(GlobalCashPositionDraft item) {
        int value = item.getStartsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("starts at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
