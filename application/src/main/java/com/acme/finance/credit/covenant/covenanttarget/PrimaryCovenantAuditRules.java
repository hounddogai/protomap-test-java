package com.acme.finance.credit.covenant.covenanttarget;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryCovenantAuditRules {
    private PrimaryCovenantAuditRules() {}

    public static PrimaryCovenantAuditValidator defaultPrimaryCovenantAuditValidator() {
        return new PrimaryCovenantAuditValidator(
                new ArrayList<>(List.of(
                        new PrimaryCovenantAuditAllowedDescriptionRule(new ArrayList<>()),
                        new PrimaryCovenantAuditRequiredDescriptionRule("primary covenant audit needs a value"),
                        new PrimaryCovenantAuditLabelLengthRule(16),
                        new PrimaryCovenantAuditVersionRangeRule(32, 3600))));
    }
}
