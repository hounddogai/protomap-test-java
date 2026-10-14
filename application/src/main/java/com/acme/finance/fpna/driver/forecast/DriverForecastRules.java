package com.acme.finance.fpna.driver.forecast;

import java.util.ArrayList;
import java.util.List;

public final class DriverForecastRules {
    private DriverForecastRules() {}

    public static DriverForecastValidator defaultDriverForecastValidator() {
        return new DriverForecastValidator(
                new ArrayList<>(List.of(
                        new DriverForecastCodeLengthRule(1000),
                        new DriverForecastExposureRangeRule(1.3, 4293.5),
                        new DriverForecastDescriptionLengthRule(86400),
                        new DriverForecastRequiredCodeRule("driver forecast needs a value"),
                        new DriverForecastEntityCodeLengthRule(80),
                        new DriverForecastPrincipalRangeRule(9.0, 516.9))));
    }
}
