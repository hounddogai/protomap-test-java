package com.acme.finance.regreport.statutoryreturn.cycle;

import java.util.ArrayList;
import java.util.List;

public final class StrictStatutoryReturnThresholdRules {
    private StrictStatutoryReturnThresholdRules() {}

    public static StrictStatutoryReturnThresholdValidator defaultStrictStatutoryReturnThresholdValidator() {
        return new StrictStatutoryReturnThresholdValidator(
                new ArrayList<>(List.of(
                        new StrictStatutoryReturnThresholdAllowedReviewerRule(new ArrayList<>(List.of("regional"))),
                        new StrictStatutoryReturnThresholdCodeLengthRule(64),
                        new StrictStatutoryReturnThresholdDescriptionLengthRule(3600),
                        new StrictStatutoryReturnThresholdQuantityRangeRule(80, 120))));
    }
}
