package com.acme.finance.taxops.taxreturn.draft;

import java.util.ArrayList;
import java.util.List;

public final class LenientTaxReturnDraftRules {
    private LenientTaxReturnDraftRules() {}

    public static LenientTaxReturnDraftValidator defaultLenientTaxReturnDraftValidator() {
        return new LenientTaxReturnDraftValidator(
                new ArrayList<>(List.of(
                        new LenientTaxReturnDraftLabelLengthRule(32),
                        new LenientTaxReturnDraftCodePrefixRule("REF"),
                        new LenientTaxReturnDraftTaxRateRangeRule(2.9, 3842.4))));
    }
}
