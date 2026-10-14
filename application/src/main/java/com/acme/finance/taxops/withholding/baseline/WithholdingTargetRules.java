package com.acme.finance.taxops.withholding.baseline;

import java.util.ArrayList;
import java.util.List;

public final class WithholdingTargetRules {
    private WithholdingTargetRules() {}

    public static WithholdingTargetValidator defaultWithholdingTargetValidator() {
        return new WithholdingTargetValidator(
                new ArrayList<>(List.of(
                        new WithholdingTargetAllowedNameRule(new ArrayList<>(List.of("legacy", "scheduled", "default"))),
                        new WithholdingTargetCodePrefixRule("OPS"),
                        new WithholdingTargetVisibleGuardRule(86400))));
    }
}
