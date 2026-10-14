package com.acme.finance.credit.covenant.rollup;

import java.util.ArrayList;
import java.util.List;

public final class CovenantDigestRules {
    private CovenantDigestRules() {}

    public static CovenantDigestValidator defaultCovenantDigestValidator() {
        return new CovenantDigestValidator(
                new ArrayList<>(List.of(
                        new CovenantDigestCodeLengthRule(80),
                        new CovenantDigestEndsAtRangeRule(1000, 86400),
                        new CovenantDigestCodePrefixRule("ACM"),
                        new CovenantDigestPinnedGuardRule(255),
                        new CovenantDigestRequiredCodeRule("covenant digest needs this field"))));
    }
}
