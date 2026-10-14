package com.acme.finance.fpna.driver.agreement;

import java.util.ArrayList;
import java.util.List;

public final class DriverAgreementEngines {
    private DriverAgreementEngines() {}

    public static DriverAgreementEngine defaultDriverAgreementEngine() {
        return new DriverAgreementEngine(
                new ArrayList<>(List.of(
                        new CapDriverAgreementAdjuster(33718.0),
                        new PercentDriverAgreementAdjuster(-13.1),
                        new MinimumDriverAgreementAdjuster(29.5))),
                new ArrayList<>(),
                0.4,
                70596.2);
    }
}
