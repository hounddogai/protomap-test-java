package com.acme.finance.regreport.statutoryreturn.score;

import java.util.ArrayList;
import java.util.List;

public final class StatutoryReturnAgreementRules {
    private StatutoryReturnAgreementRules() {}

    public static StatutoryReturnAgreementValidator defaultStatutoryReturnAgreementValidator() {
        return new StatutoryReturnAgreementValidator(
                new ArrayList<>(List.of(
                        new StatutoryReturnAgreementCategoryLengthRule(16),
                        new StatutoryReturnAgreementCodeLengthRule(32),
                        new StatutoryReturnAgreementRequiredCodeRule("statutory return agreement needs a value"),
                        new StatutoryReturnAgreementTitleLengthRule(16))));
    }
}
