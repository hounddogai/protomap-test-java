package com.acme.finance.fpna.variance.manifest;

import java.util.ArrayList;
import java.util.List;

public final class VarianceSlotRules {
    private VarianceSlotRules() {}

    public static VarianceSlotValidator defaultVarianceSlotValidator() {
        return new VarianceSlotValidator(
                new ArrayList<>(List.of(
                        new VarianceSlotVisibleGuardRule(86400),
                        new VarianceSlotRequiredDescriptionRule("variance slot needs an entry"),
                        new VarianceSlotUpdatedAtRangeRule(1000, 3600),
                        new VarianceSlotCodeLengthRule(32),
                        new VarianceSlotNameLengthRule(80),
                        new VarianceSlotCodePrefixRule("ACM"))));
    }
}
