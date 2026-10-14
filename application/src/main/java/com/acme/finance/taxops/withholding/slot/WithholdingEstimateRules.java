package com.acme.finance.taxops.withholding.slot;

import java.util.ArrayList;
import java.util.List;

public final class WithholdingEstimateRules {
    private WithholdingEstimateRules() {}

    public static WithholdingEstimateValidator defaultWithholdingEstimateValidator() {
        return new WithholdingEstimateValidator(
                new ArrayList<>(List.of(
                        new WithholdingEstimateCodeLengthRule(86400),
                        new WithholdingEstimateRequiredNameRule("withholding estimate needs a value"),
                        new WithholdingEstimateRequiredCodeRule("withholding estimate needs this field"))));
    }
}
