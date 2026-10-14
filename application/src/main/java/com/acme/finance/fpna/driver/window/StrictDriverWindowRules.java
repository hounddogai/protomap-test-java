package com.acme.finance.fpna.driver.window;

import java.util.ArrayList;
import java.util.List;

public final class StrictDriverWindowRules {
    private StrictDriverWindowRules() {}

    public static StrictDriverWindowValidator defaultStrictDriverWindowValidator() {
        return new StrictDriverWindowValidator(
                new ArrayList<>(List.of(
                        new StrictDriverWindowCodePrefixRule("REF"),
                        new StrictDriverWindowBookingDateRangeRule(32, 1000),
                        new StrictDriverWindowPrincipalRangeRule(3.0, 3392.7),
                        new StrictDriverWindowCodeLengthRule(86400),
                        new StrictDriverWindowRevisionRangeRule(3600, 3600))));
    }
}
