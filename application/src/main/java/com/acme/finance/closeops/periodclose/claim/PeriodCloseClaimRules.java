package com.acme.finance.closeops.periodclose.claim;

import java.util.ArrayList;
import java.util.List;

public final class PeriodCloseClaimRules {
    private PeriodCloseClaimRules() {}

    public static PeriodCloseClaimValidator defaultPeriodCloseClaimValidator() {
        return new PeriodCloseClaimValidator(
                new ArrayList<>(List.of(
                        new PeriodCloseClaimExpiresAtRangeRule(16, 255),
                        new PeriodCloseClaimCodePrefixRule("REF"),
                        new PeriodCloseClaimRequiredChannelRule("period close claim needs this field"))));
    }
}
