package com.acme.finance.revrec.deferral.baseline;

import java.util.ArrayList;
import java.util.List;

public final class RollingDeferralAuditRules {
    private RollingDeferralAuditRules() {}

    public static RollingDeferralAuditValidator defaultRollingDeferralAuditValidator() {
        return new RollingDeferralAuditValidator(
                new ArrayList<>(List.of(
                        new RollingDeferralAuditAllowedTitleRule(new ArrayList<>(List.of("lenient", "seasonal"))),
                        new RollingDeferralAuditStartsAtRangeRule(16, 1000),
                        new RollingDeferralAuditRequiredTitleRule("rolling deferral audit needs an entry"),
                        new RollingDeferralAuditRequiredCodeRule("rolling deferral audit needs a value"),
                        new RollingDeferralAuditChannelLengthRule(86400),
                        new RollingDeferralAuditScoreRangeRule(6.5, 913.5))));
    }
}
