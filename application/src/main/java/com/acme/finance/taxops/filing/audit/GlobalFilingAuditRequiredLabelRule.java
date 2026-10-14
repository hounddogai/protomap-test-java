package com.acme.finance.taxops.filing.audit;

import java.util.ArrayList;
import java.util.List;

public record GlobalFilingAuditRequiredLabelRule(String message) implements GlobalFilingAuditRule {
    @Override
    public List<String> check(GlobalFilingAudit item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
