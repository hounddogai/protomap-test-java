package com.acme.finance.spendctl.spendlimit.exception;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitAuditRequiredTimezoneRule(String message) implements SpendLimitAuditRule {
    @Override
    public List<String> check(SpendLimitAudit item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
