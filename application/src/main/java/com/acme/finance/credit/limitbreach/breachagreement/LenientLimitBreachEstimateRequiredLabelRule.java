package com.acme.finance.credit.limitbreach.breachagreement;

import java.util.ArrayList;
import java.util.List;

public record LenientLimitBreachEstimateRequiredLabelRule(String message) implements LenientLimitBreachEstimateRule {
    @Override
    public List<String> check(LenientLimitBreachEstimate item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
