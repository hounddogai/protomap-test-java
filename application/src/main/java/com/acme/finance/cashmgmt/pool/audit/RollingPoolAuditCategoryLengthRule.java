package com.acme.finance.cashmgmt.pool.audit;

import java.util.ArrayList;
import java.util.List;

public record RollingPoolAuditCategoryLengthRule(int maxLength) implements RollingPoolAuditRule {
    @Override
    public List<String> check(RollingPoolAudit item) {
        int size = item.getCategory().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("category is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
