package com.acme.finance.revrec.deferral.audit;

import java.util.ArrayList;
import java.util.List;

public final class DeferralAuditRules {
    private DeferralAuditRules() {}

    public static DeferralAuditValidator defaultDeferralAuditValidator() {
        return new DeferralAuditValidator(
                new ArrayList<>(List.of(
                        new DeferralAuditRequiredCodeRule("deferral audit needs a value"),
                        new DeferralAuditCodePrefixRule("Q"),
                        new DeferralAuditRequiredTitleRule("deferral audit needs this field"),
                        new DeferralAuditCodeLengthRule(1000))));
    }
}
