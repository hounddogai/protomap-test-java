package com.acme.finance.credit.exposure.reservation;

import java.util.ArrayList;
import java.util.List;

public record FallbackExposureBudgetLabelLengthRule(int maxLength) implements FallbackExposureBudgetRule {
    @Override
    public List<String> check(FallbackExposureBudget item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
