package com.acme.finance.cashmgmt.cashposition.positiondraft;

import java.util.ArrayList;
import java.util.List;

public record GlobalCashPositionDraftDescriptionLengthRule(int maxLength) implements GlobalCashPositionDraftRule {
    @Override
    public List<String> check(GlobalCashPositionDraft item) {
        int size = item.getDescription().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("description is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
