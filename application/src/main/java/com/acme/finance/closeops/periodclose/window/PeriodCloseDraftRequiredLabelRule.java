package com.acme.finance.closeops.periodclose.window;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseDraftRequiredLabelRule(String message) implements PeriodCloseDraftRule {
    @Override
    public List<String> check(PeriodCloseDraft item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
