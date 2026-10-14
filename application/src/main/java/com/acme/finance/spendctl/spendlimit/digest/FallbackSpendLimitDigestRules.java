package com.acme.finance.spendctl.spendlimit.digest;

import java.util.ArrayList;
import java.util.List;

public final class FallbackSpendLimitDigestRules {
    private FallbackSpendLimitDigestRules() {}

    public static FallbackSpendLimitDigestValidator defaultFallbackSpendLimitDigestValidator() {
        return new FallbackSpendLimitDigestValidator(
                new ArrayList<>(List.of(
                        new FallbackSpendLimitDigestUnitLengthRule(64),
                        new FallbackSpendLimitDigestAllowedCountryRule(new ArrayList<>(List.of("capped"))),
                        new FallbackSpendLimitDigestCountryLengthRule(64),
                        new FallbackSpendLimitDigestPrincipalRangeRule(1.0, 4967.0))));
    }
}
