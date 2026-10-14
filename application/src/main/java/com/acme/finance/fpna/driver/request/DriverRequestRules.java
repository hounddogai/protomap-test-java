package com.acme.finance.fpna.driver.request;

import java.util.ArrayList;
import java.util.List;

public final class DriverRequestRules {
    private DriverRequestRules() {}

    public static DriverRequestValidator defaultDriverRequestValidator() {
        return new DriverRequestValidator(
                new ArrayList<>(List.of(
                        new DriverRequestCounterpartyLengthRule(16),
                        new DriverRequestRequiredFiscalPeriodRule("driver request needs a value"),
                        new DriverRequestCreatedAtRangeRule(1000, 3600),
                        new DriverRequestRequiredLabelRule("driver request needs a value"),
                        new DriverRequestCodePrefixRule("ACM"))));
    }
}
