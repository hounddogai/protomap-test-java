package com.acme.finance.regreport.statutoryreturn.variance;

import java.util.ArrayList;
import java.util.List;

public final class LenientStatutoryReturnAgreementRules {
    private LenientStatutoryReturnAgreementRules() {}

    public static LenientStatutoryReturnAgreementValidator defaultLenientStatutoryReturnAgreementValidator() {
        return new LenientStatutoryReturnAgreementValidator(
                new ArrayList<>(List.of(
                        new LenientStatutoryReturnAgreementRequiredNameRule("lenient statutory return agreement needs an entry"),
                        new LenientStatutoryReturnAgreementCodeLengthRule(86400),
                        new LenientStatutoryReturnAgreementNameLengthRule(80),
                        new LenientStatutoryReturnAgreementQuantityRangeRule(80, 120))));
    }
}
