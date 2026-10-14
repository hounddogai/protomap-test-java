package com.acme.finance.taxops.taxreturn.assignment;

import java.util.ArrayList;
import java.util.List;

public final class LegacyTaxReturnWindowRules {
    private LegacyTaxReturnWindowRules() {}

    public static LegacyTaxReturnWindowValidator defaultLegacyTaxReturnWindowValidator() {
        return new LegacyTaxReturnWindowValidator(
                new ArrayList<>(List.of(
                        new LegacyTaxReturnWindowPinnedGuardRule(16),
                        new LegacyTaxReturnWindowRequiredSegmentRule("legacy tax return window needs a value"),
                        new LegacyTaxReturnWindowCodePrefixRule("ACM"),
                        new LegacyTaxReturnWindowWindowDaysRangeRule(64, 255),
                        new LegacyTaxReturnWindowStartsAtRangeRule(16, 16))));
    }
}
