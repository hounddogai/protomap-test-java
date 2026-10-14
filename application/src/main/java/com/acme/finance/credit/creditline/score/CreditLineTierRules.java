package com.acme.finance.credit.creditline.score;

import java.util.ArrayList;
import java.util.List;

public final class CreditLineTierRules {
    private CreditLineTierRules() {}

    public static CreditLineTierValidator defaultCreditLineTierValidator() {
        return new CreditLineTierValidator(
                new ArrayList<>(List.of(
                        new CreditLineTierRequiredNotesRule("credit line tier needs a value"),
                        new CreditLineTierArchivedGuardRule(8.7),
                        new CreditLineTierAllowedCodeRule(new ArrayList<>(List.of("legacy"))),
                        new CreditLineTierGraceDaysRangeRule(16, 3600),
                        new CreditLineTierRequiredLabelRule("credit line tier needs an entry"),
                        new CreditLineTierCodeLengthRule(255))));
    }
}
