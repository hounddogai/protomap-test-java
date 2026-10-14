package com.acme.finance.credit.creditline.audit;

import java.util.ArrayList;
import java.util.List;

public final class GlobalCreditLineTargetRules {
    private GlobalCreditLineTargetRules() {}

    public static GlobalCreditLineTargetValidator defaultGlobalCreditLineTargetValidator() {
        return new GlobalCreditLineTargetValidator(
                new ArrayList<>(List.of(
                        new GlobalCreditLineTargetTitleLengthRule(16),
                        new GlobalCreditLineTargetTaxRateRangeRule(4.9, 4232.9),
                        new GlobalCreditLineTargetRequiredChannelRule("global credit line target needs a value"),
                        new GlobalCreditLineTargetWeightRangeRule(8.9, 1701.2),
                        new GlobalCreditLineTargetCodeLengthRule(80))));
    }
}
