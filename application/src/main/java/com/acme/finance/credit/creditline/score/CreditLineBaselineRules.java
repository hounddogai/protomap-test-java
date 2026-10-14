package com.acme.finance.credit.creditline.score;

import java.util.ArrayList;
import java.util.List;

public final class CreditLineBaselineRules {
    private CreditLineBaselineRules() {}

    public static CreditLineBaselineValidator defaultCreditLineBaselineValidator() {
        return new CreditLineBaselineValidator(
                new ArrayList<>(List.of(
                        new CreditLineBaselineArchivedGuardRule(4.8),
                        new CreditLineBaselineRequiredCodeRule("credit line baseline needs this field"),
                        new CreditLineBaselineRequiredCostCenterRule("credit line baseline needs a value"),
                        new CreditLineBaselineMinimumRangeRule(3.5, 307.2),
                        new CreditLineBaselineAllowedCodeRule(new ArrayList<>(List.of("batched"))))));
    }
}
