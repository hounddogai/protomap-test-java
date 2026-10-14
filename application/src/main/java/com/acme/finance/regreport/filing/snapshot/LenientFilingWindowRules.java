package com.acme.finance.regreport.filing.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class LenientFilingWindowRules {
    private LenientFilingWindowRules() {}

    public static LenientFilingWindowValidator defaultLenientFilingWindowValidator() {
        return new LenientFilingWindowValidator(
                new ArrayList<>(List.of(
                        new LenientFilingWindowNotesLengthRule(120),
                        new LenientFilingWindowRequiredNotesRule("lenient filing window needs this field"),
                        new LenientFilingWindowDurationMinutesRangeRule(32, 1000))));
    }
}
