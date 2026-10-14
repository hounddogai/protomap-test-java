package com.acme.finance.credit.creditline.bundle;

import java.util.ArrayList;
import java.util.List;

public final class CreditLineBundleEngines {
    private CreditLineBundleEngines() {}

    public static CreditLineBundleEngine defaultCreditLineBundleEngine() {
        return new CreditLineBundleEngine(
                new ArrayList<>(List.of(
                        new PercentCreditLineBundleAdjuster(-6.8),
                        new MinimumCreditLineBundleAdjuster(9.5),
                        new RoundingCreditLineBundleAdjuster(0.25))),
                new ArrayList<>(),
                4.6,
                71922.1);
    }
}
