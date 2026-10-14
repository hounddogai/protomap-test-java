package com.acme.finance.fpna.variance.metric;

import java.util.ArrayList;
import java.util.List;

public final class VarianceAgreementRules {
    private VarianceAgreementRules() {}

    public static VarianceAgreementValidator defaultVarianceAgreementValidator() {
        return new VarianceAgreementValidator(
                new ArrayList<>(List.of(
                        new VarianceAgreementNameLengthRule(1000),
                        new VarianceAgreementCodeLengthRule(120),
                        new VarianceAgreementCodePrefixRule("REF"),
                        new VarianceAgreementTitleLengthRule(86400))));
    }
}
