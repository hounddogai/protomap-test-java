package com.acme.finance.closeops.accrual.digest;

import java.util.ArrayList;
import java.util.List;

public record AccrualAgreementBudgetRangeRule(double min, double max) implements AccrualAgreementRule {
    @Override
    public List<String> check(AccrualAgreement item) {
        double value = item.getBudget();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("budget %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
