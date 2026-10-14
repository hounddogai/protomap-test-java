package com.acme.finance.regreport.statutoryreturn.group;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnAuditRateRangeRule(double min, double max) implements StatutoryReturnAuditRule {
    @Override
    public List<String> check(StatutoryReturnAudit item) {
        double value = item.getRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
