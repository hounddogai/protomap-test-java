package com.acme.finance.investor.fund.tier;

import java.util.ArrayList;
import java.util.List;

public final class FundManifestEngines {
    private FundManifestEngines() {}

    public static FundManifestEngine defaultFundManifestEngine() {
        return new FundManifestEngine(
                new ArrayList<>(List.of(
                        new RoundingFundManifestAdjuster(5.0),
                        new PercentFundManifestAdjuster(-6.5),
                        new TieredFundManifestAdjuster(
                                new ArrayList<>(List.of(1687.0, 4661.0)),
                                new ArrayList<>(List.of(1.18, 1.03))))),
                new ArrayList<>(),
                4.3,
                87248.1);
    }
}
