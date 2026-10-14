package com.acme.finance.closeops.accrual.claim;

import java.util.ArrayList;
import java.util.List;

public final class AccrualClaimRules {
    private AccrualClaimRules() {}

    public static AccrualClaimValidator defaultAccrualClaimValidator() {
        return new AccrualClaimValidator(
                new ArrayList<>(List.of(
                        new AccrualClaimAllowedOwnerIdRule(new ArrayList<>(List.of("adaptive"))),
                        new AccrualClaimLabelLengthRule(120),
                        new AccrualClaimRequiredLocaleRule("accrual claim needs a value"))));
    }
}
