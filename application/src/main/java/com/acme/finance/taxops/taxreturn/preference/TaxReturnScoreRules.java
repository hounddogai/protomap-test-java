package com.acme.finance.taxops.taxreturn.preference;

import java.util.ArrayList;
import java.util.List;

public final class TaxReturnScoreRules {
    private TaxReturnScoreRules() {}

    public static TaxReturnScoreValidator defaultTaxReturnScoreValidator() {
        return new TaxReturnScoreValidator(
                new ArrayList<>(List.of(
                        new TaxReturnScoreNameLengthRule(3600),
                        new TaxReturnScoreAllowedCodeRule(new ArrayList<>(List.of("batched", "weighted", "fallback"))),
                        new TaxReturnScoreCodePrefixRule("Q"),
                        new TaxReturnScoreRequiredNameRule("tax return score needs this field"))));
    }
}
