package com.acme.finance.regreport.statutoryreturn.group;

import java.util.ArrayList;
import java.util.List;

public final class StatutoryReturnAuditRules {
    private StatutoryReturnAuditRules() {}

    public static StatutoryReturnAuditValidator defaultStatutoryReturnAuditValidator() {
        return new StatutoryReturnAuditValidator(
                new ArrayList<>(List.of(
                        new StatutoryReturnAuditRateRangeRule(3.5, 1150.9),
                        new StatutoryReturnAuditAllowedCodeRule(new ArrayList<>(List.of("lenient"))),
                        new StatutoryReturnAuditRequiredTitleRule("statutory return audit needs a value"),
                        new StatutoryReturnAuditTitleLengthRule(64),
                        new StatutoryReturnAuditCodePrefixRule("OPS"))));
    }
}
