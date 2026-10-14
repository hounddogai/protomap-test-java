package com.acme.finance.taxops.withholding.withholdingbundle;

import java.util.ArrayList;
import java.util.List;

public final class WithholdingExceptionRules {
    private WithholdingExceptionRules() {}

    public static WithholdingExceptionValidator defaultWithholdingExceptionValidator() {
        return new WithholdingExceptionValidator(
                new ArrayList<>(List.of(
                        new WithholdingExceptionCodePrefixRule("X"),
                        new WithholdingExceptionWeightRangeRule(4.8, 2558.8),
                        new WithholdingExceptionRequiredNotesRule("withholding exception needs a value"),
                        new WithholdingExceptionSourceLengthRule(255),
                        new WithholdingExceptionAllowedSourceRule(new ArrayList<>(List.of("fallback"))),
                        new WithholdingExceptionRequiredLabelRule("withholding exception needs this field"))));
    }
}
