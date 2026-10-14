package com.acme.finance.credit.creditline.bundle;

import java.util.ArrayList;
import java.util.List;

public final class StrictCreditLineScoreRules {
    private StrictCreditLineScoreRules() {}

    public static StrictCreditLineScoreValidator defaultStrictCreditLineScoreValidator() {
        return new StrictCreditLineScoreValidator(
                new ArrayList<>(List.of(
                        new StrictCreditLineScoreAllowedCodeRule(new ArrayList<>(List.of("rolling"))),
                        new StrictCreditLineScoreRequiredCodeRule("strict credit line score needs a value"),
                        new StrictCreditLineScoreInvoiceRefLengthRule(86400),
                        new StrictCreditLineScoreLabelLengthRule(255),
                        new StrictCreditLineScoreWeightRangeRule(1.6, 4601.3))));
    }
}
