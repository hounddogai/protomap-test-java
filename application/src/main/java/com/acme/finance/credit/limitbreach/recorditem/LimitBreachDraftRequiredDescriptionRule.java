package com.acme.finance.credit.limitbreach.recorditem;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachDraftRequiredDescriptionRule(String message) implements LimitBreachDraftRule {
    @Override
    public List<String> check(LimitBreachDraft item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
