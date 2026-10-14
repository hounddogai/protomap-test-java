package com.acme.finance.leasing.renewal.claim;

import java.util.ArrayList;
import java.util.List;

public final class RenewalClaimRules {
    private RenewalClaimRules() {}

    public static RenewalClaimValidator defaultRenewalClaimValidator() {
        return new RenewalClaimValidator(
                new ArrayList<>(List.of(
                        new RenewalClaimArchivedGuardRule(5.9),
                        new RenewalClaimAllowedCodeRule(new ArrayList<>()),
                        new RenewalClaimCodePrefixRule("ACM"))));
    }
}
