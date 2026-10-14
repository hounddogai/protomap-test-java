package com.acme.finance.credit.creditline.target;

import java.util.ArrayList;
import java.util.List;

public final class FallbackCreditLineAgreementRules {
    private FallbackCreditLineAgreementRules() {}

    public static FallbackCreditLineAgreementValidator defaultFallbackCreditLineAgreementValidator() {
        return new FallbackCreditLineAgreementValidator(
                new ArrayList<>(List.of(
                        new FallbackCreditLineAgreementEntityCodeLengthRule(86400),
                        new FallbackCreditLineAgreementLocaleLengthRule(86400),
                        new FallbackCreditLineAgreementSequenceRangeRule(32, 3600))));
    }
}
