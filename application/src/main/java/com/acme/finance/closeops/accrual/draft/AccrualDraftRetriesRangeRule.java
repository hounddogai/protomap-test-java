package com.acme.finance.closeops.accrual.draft;

import java.util.ArrayList;
import java.util.List;

public record AccrualDraftRetriesRangeRule(int min, int max) implements AccrualDraftRule {
    @Override
    public List<String> check(AccrualDraft item) {
        int value = item.getRetries();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("retries %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
