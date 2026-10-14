package com.acme.finance.fpna.driver.quota;

import java.util.ArrayList;
import java.util.List;

public final class DriverQuotaRules {
    private DriverQuotaRules() {}

    public static DriverQuotaValidator defaultDriverQuotaValidator() {
        return new DriverQuotaValidator(
                new ArrayList<>(List.of(
                        new DriverQuotaTitleLengthRule(120),
                        new DriverQuotaCapacityRangeRule(255, 1000),
                        new DriverQuotaStartsAtRangeRule(80, 1000),
                        new DriverQuotaRequiredTitleRule("driver quota needs a value"),
                        new DriverQuotaSegmentLengthRule(1000),
                        new DriverQuotaDurationMinutesRangeRule(80, 1000))));
    }
}
