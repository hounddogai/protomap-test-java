package com.acme.finance.fpna.driver.quota;

import java.util.ArrayList;
import java.util.List;

public final class DriverAdjustmentRules {
    private DriverAdjustmentRules() {}

    public static DriverAdjustmentValidator defaultDriverAdjustmentValidator() {
        return new DriverAdjustmentValidator(
                new ArrayList<>(List.of(
                        new DriverAdjustmentRequiredChecksumRule("driver adjustment needs this field"),
                        new DriverAdjustmentPinnedGuardRule(3600),
                        new DriverAdjustmentCodeLengthRule(255),
                        new DriverAdjustmentCodePrefixRule("REF"),
                        new DriverAdjustmentRequiredCodeRule("driver adjustment needs a value"))));
    }
}
