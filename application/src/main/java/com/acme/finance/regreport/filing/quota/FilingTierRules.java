package com.acme.finance.regreport.filing.quota;

import java.util.ArrayList;
import java.util.List;

public final class FilingTierRules {
    private FilingTierRules() {}

    public static FilingTierValidator defaultFilingTierValidator() {
        return new FilingTierValidator(
                new ArrayList<>(List.of(
                        new FilingTierRequiredNameRule("filing tier needs a value"),
                        new FilingTierAllowedCodeRule(new ArrayList<>()),
                        new FilingTierRequiredCodeRule("filing tier needs an entry"),
                        new FilingTierScoreRangeRule(0.2, 1536.0))));
    }
}
