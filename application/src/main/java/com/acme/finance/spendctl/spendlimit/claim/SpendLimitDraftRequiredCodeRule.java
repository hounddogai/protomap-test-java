package com.acme.finance.spendctl.spendlimit.claim;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitDraftRequiredCodeRule(String message) implements SpendLimitDraftRule {
    @Override
    public List<String> check(SpendLimitDraft item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
