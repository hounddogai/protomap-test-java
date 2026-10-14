package com.acme.finance.closeops.accrual.preference;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveAccrualEntryRequiredLabelRule(String message) implements AdaptiveAccrualEntryRule {
    @Override
    public List<String> check(AdaptiveAccrualEntry item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
