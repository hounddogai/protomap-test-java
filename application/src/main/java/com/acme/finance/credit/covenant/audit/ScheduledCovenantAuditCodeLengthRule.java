package com.acme.finance.credit.covenant.audit;

import java.util.ArrayList;
import java.util.List;

public record ScheduledCovenantAuditCodeLengthRule(int maxLength) implements ScheduledCovenantAuditRule {
    @Override
    public List<String> check(ScheduledCovenantAudit item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
