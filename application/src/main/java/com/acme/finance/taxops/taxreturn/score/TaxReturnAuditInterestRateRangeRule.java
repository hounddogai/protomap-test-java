package com.acme.finance.taxops.taxreturn.score;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnAuditInterestRateRangeRule(double min, double max) implements TaxReturnAuditRule {
    @Override
    public List<String> check(TaxReturnAudit item) {
        double value = item.getInterestRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("interest rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
