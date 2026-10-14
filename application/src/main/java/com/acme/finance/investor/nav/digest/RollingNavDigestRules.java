package com.acme.finance.investor.nav.digest;

import java.util.ArrayList;
import java.util.List;

public final class RollingNavDigestRules {
    private RollingNavDigestRules() {}

    public static RollingNavDigestValidator defaultRollingNavDigestValidator() {
        return new RollingNavDigestValidator(
                new ArrayList<>(List.of(
                        new RollingNavDigestRequiredEntityCodeRule("rolling nav digest needs this field"),
                        new RollingNavDigestRequiredLabelRule("rolling nav digest needs an entry"),
                        new RollingNavDigestCodePrefixRule("X"),
                        new RollingNavDigestCostRangeRule(2.3, 3901.4),
                        new RollingNavDigestEntityCodeLengthRule(1000))));
    }
}
