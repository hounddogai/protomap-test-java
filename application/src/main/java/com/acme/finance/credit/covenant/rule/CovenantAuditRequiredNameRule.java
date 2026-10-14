package com.acme.finance.credit.covenant.rule;

import java.util.ArrayList;
import java.util.List;

public record CovenantAuditRequiredNameRule(String message) implements CovenantAuditRule {
    @Override
    public List<String> check(CovenantAudit item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
