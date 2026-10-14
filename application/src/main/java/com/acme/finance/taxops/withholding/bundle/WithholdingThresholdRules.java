package com.acme.finance.taxops.withholding.bundle;

import java.util.ArrayList;
import java.util.List;

public final class WithholdingThresholdRules {
    private WithholdingThresholdRules() {}

    public static WithholdingThresholdValidator defaultWithholdingThresholdValidator() {
        return new WithholdingThresholdValidator(
                new ArrayList<>(List.of(
                        new WithholdingThresholdRequiredCodeRule("withholding threshold needs a value"),
                        new WithholdingThresholdCodePrefixRule("X"),
                        new WithholdingThresholdAllowedLabelRule(new ArrayList<>(List.of("regional"))),
                        new WithholdingThresholdRequiredCounterpartyRule("withholding threshold needs a value"),
                        new WithholdingThresholdExposureRangeRule(1.3, 3893.7),
                        new WithholdingThresholdCodeLengthRule(64))));
    }
}
