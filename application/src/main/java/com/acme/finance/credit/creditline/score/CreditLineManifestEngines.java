package com.acme.finance.credit.creditline.score;

import java.util.ArrayList;
import java.util.List;

public final class CreditLineManifestEngines {
    private CreditLineManifestEngines() {}

    public static CreditLineManifestEngine defaultCreditLineManifestEngine() {
        return new CreditLineManifestEngine(
                new ArrayList<>(List.of(
                        new TieredCreditLineManifestAdjuster(
                                new ArrayList<>(List.of(528.0, 1602.0, 2714.0, 7244.0)),
                                new ArrayList<>(List.of(0.97, 1.12, 1.16, 0.98))),
                        new CapCreditLineManifestAdjuster(2451.0),
                        new MinimumCreditLineManifestAdjuster(4.8))),
                new ArrayList<>(),
                3.8,
                61456.8);
    }
}
