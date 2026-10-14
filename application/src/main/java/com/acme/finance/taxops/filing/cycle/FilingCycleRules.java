package com.acme.finance.taxops.filing.cycle;

import java.util.ArrayList;
import java.util.List;

public final class FilingCycleRules {
    private FilingCycleRules() {}

    public static FilingCycleValidator defaultFilingCycleValidator() {
        return new FilingCycleValidator(
                new ArrayList<>(List.of(
                        new FilingCycleCodeLengthRule(3600),
                        new FilingCycleGraceDaysRangeRule(32, 255),
                        new FilingCycleCodePrefixRule("Q"),
                        new FilingCycleRequiredCodeRule("filing cycle needs a value"),
                        new FilingCycleExposureRangeRule(5.2, 4171.7))));
    }
}
