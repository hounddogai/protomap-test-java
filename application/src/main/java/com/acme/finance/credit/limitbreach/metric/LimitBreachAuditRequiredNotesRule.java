package com.acme.finance.credit.limitbreach.metric;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachAuditRequiredNotesRule(String message) implements LimitBreachAuditRule {
    @Override
    public List<String> check(LimitBreachAudit item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
