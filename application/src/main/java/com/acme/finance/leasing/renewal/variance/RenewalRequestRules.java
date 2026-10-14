package com.acme.finance.leasing.renewal.variance;

import java.util.ArrayList;
import java.util.List;

public final class RenewalRequestRules {
    private RenewalRequestRules() {}

    public static RenewalRequestValidator defaultRenewalRequestValidator() {
        return new RenewalRequestValidator(
                new ArrayList<>(List.of(
                        new RenewalRequestNameLengthRule(64),
                        new RenewalRequestScoreRangeRule(7.1, 4280.3),
                        new RenewalRequestRequiredCodeRule("renewal request needs a value"),
                        new RenewalRequestCodeLengthRule(1000),
                        new RenewalRequestRequiredExternalRefRule("renewal request needs an entry"),
                        new RenewalRequestExternalRefLengthRule(32))));
    }
}
