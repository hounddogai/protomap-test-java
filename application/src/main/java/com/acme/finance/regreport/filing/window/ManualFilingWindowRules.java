package com.acme.finance.regreport.filing.window;

import java.util.ArrayList;
import java.util.List;

public final class ManualFilingWindowRules {
    private ManualFilingWindowRules() {}

    public static ManualFilingWindowValidator defaultManualFilingWindowValidator() {
        return new ManualFilingWindowValidator(
                new ArrayList<>(List.of(
                        new ManualFilingWindowRateRangeRule(5.5, 1433.6),
                        new ManualFilingWindowRequiredLabelRule("manual filing window needs a value"),
                        new ManualFilingWindowAllowedCodeRule(new ArrayList<>(List.of("seasonal", "adaptive"))),
                        new ManualFilingWindowRequiredCodeRule("manual filing window needs this field"))));
    }
}
