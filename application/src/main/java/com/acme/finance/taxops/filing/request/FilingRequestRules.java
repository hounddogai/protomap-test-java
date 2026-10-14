package com.acme.finance.taxops.filing.request;

import java.util.ArrayList;
import java.util.List;

public final class FilingRequestRules {
    private FilingRequestRules() {}

    public static FilingRequestValidator defaultFilingRequestValidator() {
        return new FilingRequestValidator(
                new ArrayList<>(List.of(
                        new FilingRequestTitleLengthRule(255),
                        new FilingRequestAllowedContactEmailRule(new ArrayList<>(List.of("pending", "tiered"))),
                        new FilingRequestQuantityRangeRule(80, 80),
                        new FilingRequestRequiredTitleRule("filing request needs this field"),
                        new FilingRequestRequiredCodeRule("filing request needs a value"))));
    }
}
