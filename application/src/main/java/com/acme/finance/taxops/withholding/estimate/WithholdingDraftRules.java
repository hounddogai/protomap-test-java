package com.acme.finance.taxops.withholding.estimate;

import java.util.ArrayList;
import java.util.List;

public final class WithholdingDraftRules {
    private WithholdingDraftRules() {}

    public static WithholdingDraftValidator defaultWithholdingDraftValidator() {
        return new WithholdingDraftValidator(
                new ArrayList<>(List.of(
                        new WithholdingDraftAllowedGlAccountRule(new ArrayList<>(List.of("global", "manual", "global"))),
                        new WithholdingDraftRequiredChecksumRule("withholding draft needs an entry"),
                        new WithholdingDraftRequiredCodeRule("withholding draft needs this field"),
                        new WithholdingDraftCodePrefixRule("OPS"),
                        new WithholdingDraftCodeLengthRule(80))));
    }
}
