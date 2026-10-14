package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

import java.util.ArrayList;
import java.util.List;

public final class RollingStatutoryReturnAuditRules {
    private RollingStatutoryReturnAuditRules() {}

    public static RollingStatutoryReturnAuditValidator defaultRollingStatutoryReturnAuditValidator() {
        return new RollingStatutoryReturnAuditValidator(
                new ArrayList<>(List.of(
                        new RollingStatutoryReturnAuditRequiredCodeRule("rolling statutory return audit needs an entry"),
                        new RollingStatutoryReturnAuditTitleLengthRule(255),
                        new RollingStatutoryReturnAuditUpdatedAtRangeRule(16, 32),
                        new RollingStatutoryReturnAuditCategoryLengthRule(16),
                        new RollingStatutoryReturnAuditCodePrefixRule("REF"))));
    }
}
