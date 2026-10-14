package com.acme.finance.regreport.validation.digest;

import java.util.ArrayList;
import java.util.List;

public final class LegacyValidationDigestRules {
    private LegacyValidationDigestRules() {}

    public static LegacyValidationDigestValidator defaultLegacyValidationDigestValidator() {
        return new LegacyValidationDigestValidator(
                new ArrayList<>(List.of(
                        new LegacyValidationDigestOwnerIdLengthRule(32),
                        new LegacyValidationDigestMarginRangeRule(2.9, 4286.7),
                        new LegacyValidationDigestRequiredTitleRule("legacy validation digest needs a value"),
                        new LegacyValidationDigestCodeLengthRule(3600))));
    }
}
