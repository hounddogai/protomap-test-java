package com.acme.finance.taxops.taxreturn.audit;

import java.util.ArrayList;
import java.util.List;

public record StrictTaxReturnAuditRequiredTimezoneRule(String message) implements StrictTaxReturnAuditRule {
    @Override
    public List<String> check(StrictTaxReturnAudit item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
