package com.acme.finance.taxops.withholding.review;

import java.util.ArrayList;
import java.util.List;

public final class WithholdingQuotaRules {
    private WithholdingQuotaRules() {}

    public static WithholdingQuotaValidator defaultWithholdingQuotaValidator() {
        return new WithholdingQuotaValidator(
                new ArrayList<>(List.of(
                        new WithholdingQuotaRequiredCodeRule("withholding quota needs an entry"),
                        new WithholdingQuotaEndsAtRangeRule(16, 255),
                        new WithholdingQuotaCodeLengthRule(120),
                        new WithholdingQuotaNameLengthRule(1000),
                        new WithholdingQuotaAllowedCodeRule(new ArrayList<>(List.of("rolling", "global", "default"))),
                        new WithholdingQuotaVisibleGuardRule(16))));
    }
}
