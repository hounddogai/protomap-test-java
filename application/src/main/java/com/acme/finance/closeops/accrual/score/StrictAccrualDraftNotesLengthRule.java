package com.acme.finance.closeops.accrual.score;

import java.util.ArrayList;
import java.util.List;

public record StrictAccrualDraftNotesLengthRule(int maxLength) implements StrictAccrualDraftRule {
    @Override
    public List<String> check(StrictAccrualDraft item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
