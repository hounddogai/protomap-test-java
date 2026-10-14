package com.acme.finance.taxops.filing.audit;

import java.util.ArrayList;
import java.util.List;

public final class GlobalFilingAuditRules {
    private GlobalFilingAuditRules() {}

    public static GlobalFilingAuditValidator defaultGlobalFilingAuditValidator() {
        return new GlobalFilingAuditValidator(
                new ArrayList<>(List.of(
                        new GlobalFilingAuditCreatedAtRangeRule(64, 120),
                        new GlobalFilingAuditCategoryLengthRule(3600),
                        new GlobalFilingAuditApprovedGuardRule(6.2),
                        new GlobalFilingAuditAllowedOwnerIdRule(new ArrayList<>()),
                        new GlobalFilingAuditRequiredLabelRule("global filing audit needs an entry"),
                        new GlobalFilingAuditCodeLengthRule(32))));
    }
}
