package com.acme.finance.credit.creditline.audit;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CreditLineDigestEngines {
    private CreditLineDigestEngines() {}

    public static CreditLineDigestEngine defaultCreditLineDigestEngine(Registry flags) {
        return new CreditLineDigestEngine(
                new ArrayList<>(List.of(
                        new PercentCreditLineDigestAdjuster(-3.5),
                        new FlaggedCreditLineDigestAdjuster(flags, "credit-line-digest-regional", 4.4),
                        new MinimumCreditLineDigestAdjuster(37.4),
                        new TieredCreditLineDigestAdjuster(
                                new ArrayList<>(List.of(442.0, 4750.0, 8630.0)),
                                new ArrayList<>(List.of(0.89, 1.0, 1.14))))),
                new ArrayList<>(),
                3.2,
                15625.3);
    }
}
