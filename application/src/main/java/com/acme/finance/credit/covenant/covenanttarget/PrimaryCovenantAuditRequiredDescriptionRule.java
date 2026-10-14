package com.acme.finance.credit.covenant.covenanttarget;

import java.util.ArrayList;
import java.util.List;

public record PrimaryCovenantAuditRequiredDescriptionRule(String message) implements PrimaryCovenantAuditRule {
    @Override
    public List<String> check(PrimaryCovenantAudit item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
