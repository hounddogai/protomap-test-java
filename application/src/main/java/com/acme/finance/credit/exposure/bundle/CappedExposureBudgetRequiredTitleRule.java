package com.acme.finance.credit.exposure.bundle;

import java.util.ArrayList;
import java.util.List;

public record CappedExposureBudgetRequiredTitleRule(String message) implements CappedExposureBudgetRule {
    @Override
    public List<String> check(CappedExposureBudget item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
