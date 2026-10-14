package com.acme.finance.closeops.accrual.score;

import java.util.ArrayList;
import java.util.List;

public record StrictAccrualDraftRequiredNameRule(String message) implements StrictAccrualDraftRule {
    @Override
    public List<String> check(StrictAccrualDraft item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
