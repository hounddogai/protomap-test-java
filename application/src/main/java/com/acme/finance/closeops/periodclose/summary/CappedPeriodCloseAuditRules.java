package com.acme.finance.closeops.periodclose.summary;

import java.util.ArrayList;
import java.util.List;

public final class CappedPeriodCloseAuditRules {
    private CappedPeriodCloseAuditRules() {}

    public static CappedPeriodCloseAuditValidator defaultCappedPeriodCloseAuditValidator() {
        return new CappedPeriodCloseAuditValidator(
                new ArrayList<>(List.of(
                        new CappedPeriodCloseAuditChannelLengthRule(86400),
                        new CappedPeriodCloseAuditCodePrefixRule("X"),
                        new CappedPeriodCloseAuditRequiredCodeRule("capped period close audit needs this field"))));
    }
}
