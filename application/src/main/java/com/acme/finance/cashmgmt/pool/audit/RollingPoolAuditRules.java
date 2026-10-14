package com.acme.finance.cashmgmt.pool.audit;

import java.util.ArrayList;
import java.util.List;

public final class RollingPoolAuditRules {
    private RollingPoolAuditRules() {}

    public static RollingPoolAuditValidator defaultRollingPoolAuditValidator() {
        return new RollingPoolAuditValidator(
                new ArrayList<>(List.of(
                        new RollingPoolAuditLabelLengthRule(16),
                        new RollingPoolAuditCategoryLengthRule(255),
                        new RollingPoolAuditCodeLengthRule(32))));
    }
}
