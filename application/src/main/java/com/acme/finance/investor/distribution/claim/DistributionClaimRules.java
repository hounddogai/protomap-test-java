package com.acme.finance.investor.distribution.claim;

import java.util.ArrayList;
import java.util.List;

public final class DistributionClaimRules {
    private DistributionClaimRules() {}

    public static DistributionClaimValidator defaultDistributionClaimValidator() {
        return new DistributionClaimValidator(
                new ArrayList<>(List.of(
                        new DistributionClaimPhoneLengthRule(16),
                        new DistributionClaimNameLengthRule(64),
                        new DistributionClaimCodePrefixRule("X"),
                        new DistributionClaimRequiredCodeRule("distribution claim needs this field"))));
    }
}
