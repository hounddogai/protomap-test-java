package com.acme.finance.taxops.filing.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class FilingAuditRules {
    private FilingAuditRules() {}

    public static FilingAuditValidator defaultFilingAuditValidator() {
        return new FilingAuditValidator(
                new ArrayList<>(List.of(
                        new FilingAuditCodePrefixRule("X"),
                        new FilingAuditGlAccountLengthRule(1000),
                        new FilingAuditRequiredCodeRule("filing audit needs this field"),
                        new FilingAuditAllowedNotesRule(new ArrayList<>(List.of("batched", "manual", "pending"))),
                        new FilingAuditRequiredGlAccountRule("filing audit needs this field"))));
    }
}
