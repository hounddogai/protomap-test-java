package com.acme.finance.spendctl.spendlimit.agreement;

import java.util.ArrayList;
import java.util.List;

public final class SpendLimitAgreementEngines {
    private SpendLimitAgreementEngines() {}

    public static SpendLimitAgreementEngine defaultSpendLimitAgreementEngine() {
        return new SpendLimitAgreementEngine(
                new ArrayList<>(List.of(
                        new TieredSpendLimitAgreementAdjuster(
                                new ArrayList<>(List.of(3203.0, 4468.0, 6532.0, 9883.0)),
                                new ArrayList<>(List.of(1.0, 0.85, 0.82, 0.84))),
                        new RoundingSpendLimitAgreementAdjuster(0.05),
                        new CapSpendLimitAgreementAdjuster(15845.0),
                        new SpendLimitAgreementMarginOffsetAdjuster(1.42))),
                new ArrayList<>(),
                2.4,
                45974.9);
    }
}
