package com.acme.finance.fpna.planversion.item;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionDraftRequiredCurrencyRule(String message) implements PlanVersionDraftRule {
    @Override
    public List<String> check(PlanVersionDraft item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
