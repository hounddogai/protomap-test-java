package com.acme.finance.credit.exposure.reservation;

import java.util.ArrayList;
import java.util.List;

public record FallbackExposureBudgetCodeLengthRule(int maxLength) implements FallbackExposureBudgetRule {
    @Override
    public List<String> check(FallbackExposureBudget item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
