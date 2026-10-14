package com.acme.finance.taxops.filing.cycle;

import java.util.ArrayList;
import java.util.List;

public final class GlobalFilingCycleRules {
    private GlobalFilingCycleRules() {}

    public static GlobalFilingCycleValidator defaultGlobalFilingCycleValidator() {
        return new GlobalFilingCycleValidator(
                new ArrayList<>(List.of(
                        new GlobalFilingCycleCreatedAtRangeRule(80, 3600),
                        new GlobalFilingCycleRequiredCodeRule("global filing cycle needs this field"),
                        new GlobalFilingCycleTimezoneLengthRule(3600),
                        new GlobalFilingCycleCodePrefixRule("Q"),
                        new GlobalFilingCycleInterestRateRangeRule(0.3, 4380.5),
                        new GlobalFilingCycleCodeLengthRule(64))));
    }
}
