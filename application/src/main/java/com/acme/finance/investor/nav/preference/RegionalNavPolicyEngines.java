package com.acme.finance.investor.nav.preference;

import java.util.ArrayList;
import java.util.List;

public final class RegionalNavPolicyEngines {
    private RegionalNavPolicyEngines() {}

    public static RegionalNavPolicyEngine defaultRegionalNavPolicyEngine() {
        return new RegionalNavPolicyEngine(
                new ArrayList<>(List.of(
                        new TieredRegionalNavPolicyAdjuster(
                                new ArrayList<>(List.of(2736.0, 4962.0)),
                                new ArrayList<>(List.of(0.84, 0.81))),
                        new PercentRegionalNavPolicyAdjuster(-5.9),
                        new MinimumRegionalNavPolicyAdjuster(19.7),
                        new RoundingRegionalNavPolicyAdjuster(0.05),
                        new RegionalNavPolicyTaxRateOffsetAdjuster(1.2))),
                new ArrayList<>(),
                1.9,
                9258.0);
    }
}
