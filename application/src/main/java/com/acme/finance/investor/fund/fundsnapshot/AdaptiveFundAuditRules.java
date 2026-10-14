package com.acme.finance.investor.fund.fundsnapshot;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveFundAuditRules {
    private AdaptiveFundAuditRules() {}

    public static AdaptiveFundAuditValidator defaultAdaptiveFundAuditValidator() {
        return new AdaptiveFundAuditValidator(
                new ArrayList<>(List.of(
                        new AdaptiveFundAuditNameLengthRule(32),
                        new AdaptiveFundAuditRequiredCurrencyRule("adaptive fund audit needs a value"),
                        new AdaptiveFundAuditCodeLengthRule(120),
                        new AdaptiveFundAuditCodePrefixRule("X"),
                        new AdaptiveFundAuditEndsAtRangeRule(3600, 3600),
                        new AdaptiveFundAuditRequiredCodeRule("adaptive fund audit needs a value"))));
    }
}
