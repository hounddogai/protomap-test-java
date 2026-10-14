package com.acme.finance.cashmgmt.cashposition.positiondraft;

import java.util.ArrayList;
import java.util.List;

public record GlobalCashPositionDraftGlAccountLengthRule(int maxLength) implements GlobalCashPositionDraftRule {
    @Override
    public List<String> check(GlobalCashPositionDraft item) {
        int size = item.getGlAccount().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("gl account is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
