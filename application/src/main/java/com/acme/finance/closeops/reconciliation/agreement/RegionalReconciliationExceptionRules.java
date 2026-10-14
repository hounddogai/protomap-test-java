package com.acme.finance.closeops.reconciliation.agreement;

import java.util.ArrayList;
import java.util.List;

public final class RegionalReconciliationExceptionRules {
    private RegionalReconciliationExceptionRules() {}

    public static RegionalReconciliationExceptionValidator defaultRegionalReconciliationExceptionValidator() {
        return new RegionalReconciliationExceptionValidator(
                new ArrayList<>(List.of(
                        new RegionalReconciliationExceptionCodePrefixRule("REF"),
                        new RegionalReconciliationExceptionRequiredNameRule("regional reconciliation exception needs a value"),
                        new RegionalReconciliationExceptionRequiredCodeRule("regional reconciliation exception needs a value"),
                        new RegionalReconciliationExceptionNameLengthRule(255),
                        new RegionalReconciliationExceptionApprovalLimitRangeRule(5.9, 3363.0),
                        new RegionalReconciliationExceptionAllowedCodeRule(new ArrayList<>(List.of("lenient", "capped"))))));
    }
}
