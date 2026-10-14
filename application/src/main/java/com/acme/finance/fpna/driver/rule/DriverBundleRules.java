package com.acme.finance.fpna.driver.rule;

import java.util.ArrayList;
import java.util.List;

public final class DriverBundleRules {
    private DriverBundleRules() {}

    public static DriverBundleValidator defaultDriverBundleValidator() {
        return new DriverBundleValidator(
                new ArrayList<>(List.of(
                        new DriverBundleRequiredEntityCodeRule("driver bundle needs an entry"),
                        new DriverBundleLabelLengthRule(3600),
                        new DriverBundleCodeLengthRule(255),
                        new DriverBundleRequiredCodeRule("driver bundle needs a value"))));
    }
}
