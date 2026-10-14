package com.acme.finance.closeops.accrual.slot;

import java.util.ArrayList;
import java.util.List;

public final class AccrualCheckpointRules {
    private AccrualCheckpointRules() {}

    public static AccrualCheckpointValidator defaultAccrualCheckpointValidator() {
        return new AccrualCheckpointValidator(
                new ArrayList<>(List.of(
                        new AccrualCheckpointAllowedCountryRule(new ArrayList<>()),
                        new AccrualCheckpointRequiredCodeRule("accrual checkpoint needs an entry"),
                        new AccrualCheckpointCountryLengthRule(255),
                        new AccrualCheckpointRequiredCountryRule("accrual checkpoint needs a value"),
                        new AccrualCheckpointNameLengthRule(1000),
                        new AccrualCheckpointRevisionRangeRule(255, 86400))));
    }
}
