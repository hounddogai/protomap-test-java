package com.acme.finance.regreport.statutoryreturn.score;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryStatutoryReturnVarianceRules {
    private PrimaryStatutoryReturnVarianceRules() {}

    public static PrimaryStatutoryReturnVarianceValidator defaultPrimaryStatutoryReturnVarianceValidator() {
        return new PrimaryStatutoryReturnVarianceValidator(
                new ArrayList<>(List.of(
                        new PrimaryStatutoryReturnVarianceLedgerCodeLengthRule(86400),
                        new PrimaryStatutoryReturnVarianceMarginRangeRule(4.8, 3938.7),
                        new PrimaryStatutoryReturnVarianceCodePrefixRule("X"))));
    }
}
