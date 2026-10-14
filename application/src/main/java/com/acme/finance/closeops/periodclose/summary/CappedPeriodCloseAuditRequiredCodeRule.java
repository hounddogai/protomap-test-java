package com.acme.finance.closeops.periodclose.summary;

import java.util.ArrayList;
import java.util.List;

public record CappedPeriodCloseAuditRequiredCodeRule(String message) implements CappedPeriodCloseAuditRule {
    @Override
    public List<String> check(CappedPeriodCloseAudit item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
