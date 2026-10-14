package com.acme.finance.fpna.driver.rule;

import java.util.ArrayList;
import java.util.List;

public final class CappedDriverOverrideRules {
    private CappedDriverOverrideRules() {}

    public static CappedDriverOverrideValidator defaultCappedDriverOverrideValidator() {
        return new CappedDriverOverrideValidator(
                new ArrayList<>(List.of(
                        new CappedDriverOverrideAmountRangeRule(5.2, 429.1),
                        new CappedDriverOverrideSummaryLengthRule(80),
                        new CappedDriverOverrideRequiredEntityCodeRule("capped driver override needs a value"))));
    }
}
