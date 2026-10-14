package com.acme.finance.closeops.elimination.audit;

import java.util.ArrayList;
import java.util.List;

public record LenientEliminationAuditTaxRateRangeRule(double min, double max) implements LenientEliminationAuditRule {
    @Override
    public List<String> check(LenientEliminationAudit item) {
        double value = item.getTaxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tax rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
