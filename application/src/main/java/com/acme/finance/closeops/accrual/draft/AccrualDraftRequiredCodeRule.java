package com.acme.finance.closeops.accrual.draft;

import java.util.ArrayList;
import java.util.List;

public record AccrualDraftRequiredCodeRule(String message) implements AccrualDraftRule {
    @Override
    public List<String> check(AccrualDraft item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
