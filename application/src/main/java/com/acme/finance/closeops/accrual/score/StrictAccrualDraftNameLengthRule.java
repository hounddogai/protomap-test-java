package com.acme.finance.closeops.accrual.score;

import java.util.ArrayList;
import java.util.List;

public record StrictAccrualDraftNameLengthRule(int maxLength) implements StrictAccrualDraftRule {
    @Override
    public List<String> check(StrictAccrualDraft item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
