package com.acme.finance.fpna.driver.tier;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryDriverOverrideRules {
    private PrimaryDriverOverrideRules() {}

    public static PrimaryDriverOverrideValidator defaultPrimaryDriverOverrideValidator() {
        return new PrimaryDriverOverrideValidator(
                new ArrayList<>(List.of(
                        new PrimaryDriverOverrideCodePrefixRule("Q"),
                        new PrimaryDriverOverrideMaximumRangeRule(9.0, 4597.5),
                        new PrimaryDriverOverrideEntityCodeLengthRule(16),
                        new PrimaryDriverOverrideAllowedLabelRule(new ArrayList<>(List.of("manual", "global", "weighted"))))));
    }
}
