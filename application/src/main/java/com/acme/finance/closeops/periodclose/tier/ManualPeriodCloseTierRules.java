package com.acme.finance.closeops.periodclose.tier;

import java.util.ArrayList;
import java.util.List;

public final class ManualPeriodCloseTierRules {
    private ManualPeriodCloseTierRules() {}

    public static ManualPeriodCloseTierValidator defaultManualPeriodCloseTierValidator() {
        return new ManualPeriodCloseTierValidator(
                new ArrayList<>(List.of(
                        new ManualPeriodCloseTierRequiredCodeRule("manual period close tier needs a value"),
                        new ManualPeriodCloseTierRequiredNameRule("manual period close tier needs a value"),
                        new ManualPeriodCloseTierAllowedCodeRule(new ArrayList<>(List.of("pending", "lenient"))),
                        new ManualPeriodCloseTierBatchSizeRangeRule(32, 255))));
    }
}
