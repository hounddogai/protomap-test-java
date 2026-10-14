package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

import java.util.ArrayList;
import java.util.List;

public record RollingStatutoryReturnAuditUpdatedAtRangeRule(
        int min,
        int max) implements RollingStatutoryReturnAuditRule {
    @Override
    public List<String> check(RollingStatutoryReturnAudit item) {
        int value = item.getUpdatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("updated at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
