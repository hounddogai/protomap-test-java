package com.acme.finance.credit.covenant.template;

import java.util.ArrayList;
import java.util.List;

public final class ManualCovenantDigestRules {
    private ManualCovenantDigestRules() {}

    public static ManualCovenantDigestValidator defaultManualCovenantDigestValidator() {
        return new ManualCovenantDigestValidator(
                new ArrayList<>(List.of(
                        new ManualCovenantDigestCodeLengthRule(1000),
                        new ManualCovenantDigestCapacityRangeRule(16, 255),
                        new ManualCovenantDigestCeilingRangeRule(2.4, 3744.7),
                        new ManualCovenantDigestCreatedAtRangeRule(64, 3600),
                        new ManualCovenantDigestRequiredCodeRule("manual covenant digest needs this field"))));
    }
}
