package com.acme.finance.fpna.driver.plan;

import java.util.ArrayList;
import java.util.List;

public final class FallbackDriverTargetRules {
    private FallbackDriverTargetRules() {}

    public static FallbackDriverTargetValidator defaultFallbackDriverTargetValidator() {
        return new FallbackDriverTargetValidator(
                new ArrayList<>(List.of(
                        new FallbackDriverTargetCodePrefixRule("Q"),
                        new FallbackDriverTargetCodeLengthRule(32),
                        new FallbackDriverTargetBatchSizeRangeRule(255, 1000))));
    }
}
