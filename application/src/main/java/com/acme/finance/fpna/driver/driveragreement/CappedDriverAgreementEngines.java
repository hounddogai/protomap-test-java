package com.acme.finance.fpna.driver.driveragreement;

import java.util.ArrayList;
import java.util.List;

public final class CappedDriverAgreementEngines {
    private CappedDriverAgreementEngines() {}

    public static CappedDriverAgreementEngine defaultCappedDriverAgreementEngine() {
        return new CappedDriverAgreementEngine(
                new ArrayList<>(List.of(
                        new PercentCappedDriverAgreementAdjuster(8.8),
                        new MinimumCappedDriverAgreementAdjuster(36.4),
                        new CappedDriverAgreementTenorDaysOffsetAdjuster(1.53),
                        new CapCappedDriverAgreementAdjuster(2270.0))),
                new ArrayList<>(),
                2.4,
                47810.8);
    }
}
