package com.acme.finance.taxops.filing.adjustment;

import java.util.ArrayList;
import java.util.List;

public record FilingAuditRequiredGlAccountRule(String message) implements FilingAuditRule {
    @Override
    public List<String> check(FilingAudit item) {
        if ("".equals(item.getGlAccount().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
