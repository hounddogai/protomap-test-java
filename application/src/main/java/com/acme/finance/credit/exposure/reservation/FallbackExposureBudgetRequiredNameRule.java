package com.acme.finance.credit.exposure.reservation;

import java.util.ArrayList;
import java.util.List;

public record FallbackExposureBudgetRequiredNameRule(String message) implements FallbackExposureBudgetRule {
    @Override
    public List<String> check(FallbackExposureBudget item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
