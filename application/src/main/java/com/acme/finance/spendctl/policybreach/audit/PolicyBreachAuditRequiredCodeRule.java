package com.acme.finance.spendctl.policybreach.audit;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachAuditRequiredCodeRule(String message) implements PolicyBreachAuditRule {
    @Override
    public List<String> check(PolicyBreachAudit item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
