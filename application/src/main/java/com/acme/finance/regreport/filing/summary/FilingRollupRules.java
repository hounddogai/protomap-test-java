package com.acme.finance.regreport.filing.summary;

import java.util.ArrayList;
import java.util.List;

public final class FilingRollupRules {
    private FilingRollupRules() {}

    public static FilingRollupValidator defaultFilingRollupValidator() {
        return new FilingRollupValidator(
                new ArrayList<>(List.of(
                        new FilingRollupCodeLengthRule(3600),
                        new FilingRollupVisibleGuardRule(86400),
                        new FilingRollupTitleLengthRule(255),
                        new FilingRollupAllowedTitleRule(new ArrayList<>(List.of("lenient"))),
                        new FilingRollupRequiredLabelRule("filing rollup needs an entry"),
                        new FilingRollupRequiredCodeRule("filing rollup needs a value"))));
    }
}
