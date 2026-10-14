package com.acme.finance.regreport.filing.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class FilingWindowRules {
    private FilingWindowRules() {}

    public static FilingWindowValidator defaultFilingWindowValidator() {
        return new FilingWindowValidator(
                new ArrayList<>(List.of(
                        new FilingWindowPrincipalRangeRule(4.5, 663.4),
                        new FilingWindowAllowedCodeRule(new ArrayList<>(List.of("adaptive", "global", "global"))),
                        new FilingWindowRequiredEntityCodeRule("filing window needs an entry"),
                        new FilingWindowFxRateRangeRule(4.7, 1399.5),
                        new FilingWindowReviewerLengthRule(3600),
                        new FilingWindowNameLengthRule(1000))));
    }
}
