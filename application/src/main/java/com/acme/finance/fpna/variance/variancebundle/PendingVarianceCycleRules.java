package com.acme.finance.fpna.variance.variancebundle;

import java.util.ArrayList;
import java.util.List;

public final class PendingVarianceCycleRules {
    private PendingVarianceCycleRules() {}

    public static PendingVarianceCycleValidator defaultPendingVarianceCycleValidator() {
        return new PendingVarianceCycleValidator(
                new ArrayList<>(List.of(
                        new PendingVarianceCycleRequiredPhoneRule("pending variance cycle needs an entry"),
                        new PendingVarianceCycleTaxRateRangeRule(0.1, 3966.2),
                        new PendingVarianceCycleEndsAtRangeRule(16, 1000),
                        new PendingVarianceCycleCodeLengthRule(3600),
                        new PendingVarianceCycleMinimumRangeRule(6.1, 3263.2),
                        new PendingVarianceCyclePhoneLengthRule(1000))));
    }
}
