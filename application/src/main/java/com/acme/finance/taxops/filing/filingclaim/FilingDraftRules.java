package com.acme.finance.taxops.filing.filingclaim;

import java.util.ArrayList;
import java.util.List;

public final class FilingDraftRules {
    private FilingDraftRules() {}

    public static FilingDraftValidator defaultFilingDraftValidator() {
        return new FilingDraftValidator(
                new ArrayList<>(List.of(
                        new FilingDraftLocaleLengthRule(64),
                        new FilingDraftEndsAtRangeRule(16, 1000),
                        new FilingDraftRequiredSummaryRule("filing draft needs an entry"))));
    }
}
