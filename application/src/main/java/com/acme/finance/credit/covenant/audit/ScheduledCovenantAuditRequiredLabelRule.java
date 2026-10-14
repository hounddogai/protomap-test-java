package com.acme.finance.credit.covenant.audit;

import java.util.ArrayList;
import java.util.List;

public record ScheduledCovenantAuditRequiredLabelRule(String message) implements ScheduledCovenantAuditRule {
    @Override
    public List<String> check(ScheduledCovenantAudit item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
