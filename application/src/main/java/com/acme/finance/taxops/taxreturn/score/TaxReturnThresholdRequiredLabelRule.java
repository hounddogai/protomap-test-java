package com.acme.finance.taxops.taxreturn.score;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnThresholdRequiredLabelRule(String message) implements TaxReturnThresholdRule {
    @Override
    public List<String> check(TaxReturnThreshold item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
