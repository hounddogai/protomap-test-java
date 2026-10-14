package com.acme.finance.credit.covenant.audit;

import java.util.ArrayList;
import java.util.List;

public record ScheduledCovenantAuditDiscountRangeRule(double min, double max) implements ScheduledCovenantAuditRule {
    @Override
    public List<String> check(ScheduledCovenantAudit item) {
        double value = item.getDiscount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("discount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
