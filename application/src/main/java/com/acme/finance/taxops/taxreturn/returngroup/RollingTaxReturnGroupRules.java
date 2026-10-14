package com.acme.finance.taxops.taxreturn.returngroup;

import java.util.ArrayList;
import java.util.List;

public final class RollingTaxReturnGroupRules {
    private RollingTaxReturnGroupRules() {}

    public static RollingTaxReturnGroupValidator defaultRollingTaxReturnGroupValidator() {
        return new RollingTaxReturnGroupValidator(
                new ArrayList<>(List.of(
                        new RollingTaxReturnGroupRequiredSegmentRule("rolling tax return group needs this field"),
                        new RollingTaxReturnGroupPriorityRangeRule(32, 80),
                        new RollingTaxReturnGroupCodePrefixRule("ACM"))));
    }
}
