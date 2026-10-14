package com.acme.finance.cashmgmt.pool.audit;

import java.util.ArrayList;
import java.util.List;

public record RollingPoolAuditLabelLengthRule(int maxLength) implements RollingPoolAuditRule {
    @Override
    public List<String> check(RollingPoolAudit item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
