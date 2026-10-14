package com.acme.finance.taxops.filing.claim;

import java.util.ArrayList;
import java.util.List;

public final class FilingClaimRules {
    private FilingClaimRules() {}

    public static FilingClaimValidator defaultFilingClaimValidator() {
        return new FilingClaimValidator(
                new ArrayList<>(List.of(
                        new FilingClaimTitleLengthRule(255),
                        new FilingClaimRatioRangeRule(4.3, 2820.5),
                        new FilingClaimMarginRangeRule(0.8, 2418.9),
                        new FilingClaimRequiredChannelRule("filing claim needs this field"),
                        new FilingClaimRequiredExternalRefRule("filing claim needs a value"))));
    }
}
