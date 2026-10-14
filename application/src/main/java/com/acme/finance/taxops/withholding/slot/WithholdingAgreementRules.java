package com.acme.finance.taxops.withholding.slot;

import java.util.ArrayList;
import java.util.List;

public final class WithholdingAgreementRules {
    private WithholdingAgreementRules() {}

    public static WithholdingAgreementValidator defaultWithholdingAgreementValidator() {
        return new WithholdingAgreementValidator(
                new ArrayList<>(List.of(
                        new WithholdingAgreementCodePrefixRule("ACM"),
                        new WithholdingAgreementRequiredNameRule("withholding agreement needs this field"),
                        new WithholdingAgreementAllowedCategoryRule(new ArrayList<>(List.of("batched"))))));
    }
}
