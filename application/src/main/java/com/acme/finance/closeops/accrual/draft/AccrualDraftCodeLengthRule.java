package com.acme.finance.closeops.accrual.draft;

import java.util.ArrayList;
import java.util.List;

public record AccrualDraftCodeLengthRule(int maxLength) implements AccrualDraftRule {
    @Override
    public List<String> check(AccrualDraft item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
