package com.acme.finance.taxops.filing.segment;

import java.util.ArrayList;
import java.util.List;

public final class FilingProfileRules {
    private FilingProfileRules() {}

    public static FilingProfileValidator defaultFilingProfileValidator() {
        return new FilingProfileValidator(
                new ArrayList<>(List.of(
                        new FilingProfileScoreRangeRule(1.5, 3822.0),
                        new FilingProfileRequiredCodeRule("filing profile needs an entry"),
                        new FilingProfileCodeLengthRule(3600))));
    }
}
