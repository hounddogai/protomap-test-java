package com.acme.finance.taxops.taxreturn.returnaudit;

import java.util.ArrayList;
import java.util.List;

public final class FallbackTaxReturnAuditRules {
    private FallbackTaxReturnAuditRules() {}

    public static FallbackTaxReturnAuditValidator defaultFallbackTaxReturnAuditValidator() {
        return new FallbackTaxReturnAuditValidator(
                new ArrayList<>(List.of(
                        new FallbackTaxReturnAuditCreatedAtRangeRule(120, 3600),
                        new FallbackTaxReturnAuditRequiredSourceRule("fallback tax return audit needs an entry"),
                        new FallbackTaxReturnAuditCodeLengthRule(64),
                        new FallbackTaxReturnAuditCodePrefixRule("Q"),
                        new FallbackTaxReturnAuditRequiredTitleRule("fallback tax return audit needs a value"),
                        new FallbackTaxReturnAuditAllowedTitleRule(new ArrayList<>(List.of("lenient", "legacy"))))));
    }
}
