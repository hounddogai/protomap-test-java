package com.acme.finance.fpna.driver.milestone;

import java.util.ArrayList;
import java.util.List;

public final class DriverAllocationRules {
    private DriverAllocationRules() {}

    public static DriverAllocationValidator defaultDriverAllocationValidator() {
        return new DriverAllocationValidator(
                new ArrayList<>(List.of(
                        new DriverAllocationRequiredCodeRule("driver allocation needs a value"),
                        new DriverAllocationNameLengthRule(32),
                        new DriverAllocationRequiredNameRule("driver allocation needs an entry"),
                        new DriverAllocationCodePrefixRule("Q"),
                        new DriverAllocationCounterpartyLengthRule(1000))));
    }
}
