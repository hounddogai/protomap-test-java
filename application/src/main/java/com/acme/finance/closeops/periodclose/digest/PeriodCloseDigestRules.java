package com.acme.finance.closeops.periodclose.digest;

import java.util.ArrayList;
import java.util.List;

public final class PeriodCloseDigestRules {
    private PeriodCloseDigestRules() {}

    public static PeriodCloseDigestValidator defaultPeriodCloseDigestValidator() {
        return new PeriodCloseDigestValidator(
                new ArrayList<>(List.of(
                        new PeriodCloseDigestEntityCodeLengthRule(32),
                        new PeriodCloseDigestAllowedCodeRule(new ArrayList<>(List.of("regional", "primary"))),
                        new PeriodCloseDigestWeightRangeRule(5.7, 1932.5),
                        new PeriodCloseDigestCodePrefixRule("Q"),
                        new PeriodCloseDigestRequiredCodeRule("period close digest needs a value"),
                        new PeriodCloseDigestPrincipalRangeRule(8.9, 3783.9))));
    }
}
