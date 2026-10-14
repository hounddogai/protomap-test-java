package com.acme.finance.regreport.filing.tier;

import java.util.ArrayList;
import java.util.List;

public final class StrictFilingRequestRules {
    private StrictFilingRequestRules() {}

    public static StrictFilingRequestValidator defaultStrictFilingRequestValidator() {
        return new StrictFilingRequestValidator(
                new ArrayList<>(List.of(
                        new StrictFilingRequestUpdatedAtRangeRule(16, 64),
                        new StrictFilingRequestPinnedGuardRule(64),
                        new StrictFilingRequestRequiredCodeRule("strict filing request needs an entry"),
                        new StrictFilingRequestRequiredTitleRule("strict filing request needs a value"))));
    }
}
