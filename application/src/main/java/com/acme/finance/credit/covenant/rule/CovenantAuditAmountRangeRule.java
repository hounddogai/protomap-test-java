package com.acme.finance.credit.covenant.rule;

import java.util.ArrayList;
import java.util.List;

public record CovenantAuditAmountRangeRule(double min, double max) implements CovenantAuditRule {
    @Override
    public List<String> check(CovenantAudit item) {
        double value = item.getAmount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("amount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
