package com.acme.finance.credit.covenant.covenanttarget;

import java.util.ArrayList;
import java.util.List;

public record PrimaryCovenantAuditVersionRangeRule(int min, int max) implements PrimaryCovenantAuditRule {
    @Override
    public List<String> check(PrimaryCovenantAudit item) {
        int value = item.getVersion();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("version %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
