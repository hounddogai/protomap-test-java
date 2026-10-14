package com.acme.finance.closeops.accrual.quota;

import java.util.ArrayList;
import java.util.List;

public final class StrictAccrualTargetRules {
    private StrictAccrualTargetRules() {}

    public static StrictAccrualTargetValidator defaultStrictAccrualTargetValidator() {
        return new StrictAccrualTargetValidator(
                new ArrayList<>(List.of(
                        new StrictAccrualTargetCodePrefixRule("OPS"),
                        new StrictAccrualTargetTitleLengthRule(255),
                        new StrictAccrualTargetRequiredTitleRule("strict accrual target needs this field"),
                        new StrictAccrualTargetCodeLengthRule(80),
                        new StrictAccrualTargetCounterpartyLengthRule(80))));
    }
}
