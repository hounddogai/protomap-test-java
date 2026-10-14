package com.acme.finance.fpna.driver.window;

import java.util.ArrayList;
import java.util.List;

public final class DriverExceptionRules {
    private DriverExceptionRules() {}

    public static DriverExceptionValidator defaultDriverExceptionValidator() {
        return new DriverExceptionValidator(
                new ArrayList<>(List.of(
                        new DriverExceptionNameLengthRule(80),
                        new DriverExceptionAllowedNameRule(new ArrayList<>(List.of("tiered", "pending", "capped"))),
                        new DriverExceptionCodeLengthRule(255))));
    }
}
