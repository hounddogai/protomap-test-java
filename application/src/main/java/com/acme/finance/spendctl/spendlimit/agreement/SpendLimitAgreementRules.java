package com.acme.finance.spendctl.spendlimit.agreement;

import java.util.ArrayList;
import java.util.List;

public final class SpendLimitAgreementRules {
    private SpendLimitAgreementRules() {}

    public static SpendLimitAgreementValidator defaultSpendLimitAgreementValidator() {
        return new SpendLimitAgreementValidator(
                new ArrayList<>(List.of(
                        new SpendLimitAgreementLabelLengthRule(120),
                        new SpendLimitAgreementRequiredLabelRule("spend limit agreement needs a value"),
                        new SpendLimitAgreementCodePrefixRule("ACM"),
                        new SpendLimitAgreementRequiredNameRule("spend limit agreement needs a value"),
                        new SpendLimitAgreementNameLengthRule(1000))));
    }
}
