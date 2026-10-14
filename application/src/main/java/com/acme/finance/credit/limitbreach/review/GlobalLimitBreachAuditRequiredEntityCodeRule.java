package com.acme.finance.credit.limitbreach.review;

import java.util.ArrayList;
import java.util.List;

public record GlobalLimitBreachAuditRequiredEntityCodeRule(String message) implements GlobalLimitBreachAuditRule {
    @Override
    public List<String> check(GlobalLimitBreachAudit item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
