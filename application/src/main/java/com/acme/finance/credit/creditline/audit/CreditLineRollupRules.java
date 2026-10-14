package com.acme.finance.credit.creditline.audit;

import java.util.ArrayList;
import java.util.List;

public final class CreditLineRollupRules {
    private CreditLineRollupRules() {}

    public static CreditLineRollupValidator defaultCreditLineRollupValidator() {
        return new CreditLineRollupValidator(
                new ArrayList<>(List.of(
                        new CreditLineRollupNameLengthRule(64),
                        new CreditLineRollupThresholdRangeRule(7.9, 3855.5),
                        new CreditLineRollupRequiredNotesRule("credit line rollup needs an entry"),
                        new CreditLineRollupCodeLengthRule(64),
                        new CreditLineRollupCodePrefixRule("Q"),
                        new CreditLineRollupNotesLengthRule(32))));
    }
}
