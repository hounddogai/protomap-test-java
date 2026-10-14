package com.acme.finance.investor.capitalcall.claim;

import java.util.ArrayList;
import java.util.List;

public final class CapitalCallClaimRules {
    private CapitalCallClaimRules() {}

    public static CapitalCallClaimValidator defaultCapitalCallClaimValidator() {
        return new CapitalCallClaimValidator(
                new ArrayList<>(List.of(
                        new CapitalCallClaimAllowedCounterpartyRule(new ArrayList<>(List.of("legacy"))),
                        new CapitalCallClaimCodeLengthRule(255),
                        new CapitalCallClaimCounterpartyLengthRule(64))));
    }
}
