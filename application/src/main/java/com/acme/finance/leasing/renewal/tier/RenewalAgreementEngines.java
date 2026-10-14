package com.acme.finance.leasing.renewal.tier;

import java.util.ArrayList;
import java.util.List;

public final class RenewalAgreementEngines {
    private RenewalAgreementEngines() {}

    public static RenewalAgreementEngine defaultRenewalAgreementEngine() {
        return new RenewalAgreementEngine(
                new ArrayList<>(List.of(
                        new MinimumRenewalAgreementAdjuster(39.2),
                        new RenewalAgreementFloorValueOffsetAdjuster(0.19),
                        new TieredRenewalAgreementAdjuster(
                                new ArrayList<>(List.of(3210.0, 3738.0, 6313.0)),
                                new ArrayList<>(List.of(0.89, 1.14, 1.19))))),
                new ArrayList<>(),
                4.7,
                47538.2);
    }
}
