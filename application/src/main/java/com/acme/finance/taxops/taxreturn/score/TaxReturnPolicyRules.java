package com.acme.finance.taxops.taxreturn.score;

import java.util.ArrayList;
import java.util.List;

public final class TaxReturnPolicyRules {
    private TaxReturnPolicyRules() {}

    public static TaxReturnPolicyValidator defaultTaxReturnPolicyValidator() {
        return new TaxReturnPolicyValidator(
                new ArrayList<>(List.of(
                        new TaxReturnPolicyTitleLengthRule(64),
                        new TaxReturnPolicyRequiredCodeRule("tax return policy needs a value"),
                        new TaxReturnPolicyAllowedCodeRule(new ArrayList<>(List.of("rolling"))),
                        new TaxReturnPolicySegmentLengthRule(120))));
    }
}
