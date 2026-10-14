package com.acme.finance.fpna.allocation.bundle;

import java.util.ArrayList;
import java.util.List;

public final class LegacyAllocationDigestRules {
    private LegacyAllocationDigestRules() {}

    public static LegacyAllocationDigestValidator defaultLegacyAllocationDigestValidator() {
        return new LegacyAllocationDigestValidator(
                new ArrayList<>(List.of(
                        new LegacyAllocationDigestAllowedSummaryRule(new ArrayList<>(List.of("pending", "regional", "default"))),
                        new LegacyAllocationDigestValueDateRangeRule(32, 80),
                        new LegacyAllocationDigestCodeLengthRule(255),
                        new LegacyAllocationDigestCodePrefixRule("X"),
                        new LegacyAllocationDigestRequiredPhoneRule("legacy allocation digest needs a value"))));
    }
}
