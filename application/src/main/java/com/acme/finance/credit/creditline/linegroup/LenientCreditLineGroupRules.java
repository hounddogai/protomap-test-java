package com.acme.finance.credit.creditline.linegroup;

import java.util.ArrayList;
import java.util.List;

public final class LenientCreditLineGroupRules {
    private LenientCreditLineGroupRules() {}

    public static LenientCreditLineGroupValidator defaultLenientCreditLineGroupValidator() {
        return new LenientCreditLineGroupValidator(
                new ArrayList<>(List.of(
                        new LenientCreditLineGroupCodePrefixRule("X"),
                        new LenientCreditLineGroupNameLengthRule(1000),
                        new LenientCreditLineGroupArchivedGuardRule(1000),
                        new LenientCreditLineGroupAllowedRegionRule(new ArrayList<>(List.of("scheduled", "adaptive"))),
                        new LenientCreditLineGroupRequiredCodeRule("lenient credit line group needs this field"))));
    }
}
