package com.acme.finance.fpna.driver.milestone;

import java.util.ArrayList;
import java.util.List;

public final class FallbackDriverDigestRules {
    private FallbackDriverDigestRules() {}

    public static FallbackDriverDigestValidator defaultFallbackDriverDigestValidator() {
        return new FallbackDriverDigestValidator(
                new ArrayList<>(List.of(
                        new FallbackDriverDigestNameLengthRule(64),
                        new FallbackDriverDigestCountryLengthRule(16),
                        new FallbackDriverDigestDurationMinutesRangeRule(32, 32),
                        new FallbackDriverDigestRequiredCodeRule("fallback driver digest needs this field"))));
    }
}
