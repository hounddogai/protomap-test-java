package com.acme.finance.taxops.withholding.bundle;

import java.util.ArrayList;
import java.util.List;

public final class WithholdingRequestRules {
    private WithholdingRequestRules() {}

    public static WithholdingRequestValidator defaultWithholdingRequestValidator() {
        return new WithholdingRequestValidator(
                new ArrayList<>(List.of(
                        new WithholdingRequestLimitRangeRule(120, 1000),
                        new WithholdingRequestAllowedCodeRule(new ArrayList<>(List.of("scheduled"))),
                        new WithholdingRequestRequiredNameRule("withholding request needs a value"))));
    }
}
