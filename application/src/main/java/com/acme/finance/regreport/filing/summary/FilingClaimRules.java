package com.acme.finance.regreport.filing.summary;

import java.util.ArrayList;
import java.util.List;

public final class FilingClaimRules {
    private FilingClaimRules() {}

    public static FilingClaimValidator defaultFilingClaimValidator() {
        return new FilingClaimValidator(
                new ArrayList<>(List.of(
                        new FilingClaimRequiredCurrencyRule("filing claim needs an entry"),
                        new FilingClaimRequiredCodeRule("filing claim needs this field"),
                        new FilingClaimQuantityRangeRule(80, 255))));
    }
}
