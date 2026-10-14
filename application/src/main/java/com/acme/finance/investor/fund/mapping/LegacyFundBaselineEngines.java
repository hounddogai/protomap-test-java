package com.acme.finance.investor.fund.mapping;

import java.util.ArrayList;
import java.util.List;

public final class LegacyFundBaselineEngines {
    private LegacyFundBaselineEngines() {}

    public static LegacyFundBaselineEngine defaultLegacyFundBaselineEngine() {
        return new LegacyFundBaselineEngine(
                new ArrayList<>(List.of(
                        new RoundingLegacyFundBaselineAdjuster(1.0),
                        new TieredLegacyFundBaselineAdjuster(
                                new ArrayList<>(List.of(1237.0, 6354.0, 9905.0)),
                                new ArrayList<>(List.of(0.95, 0.88, 0.8))),
                        new MinimumLegacyFundBaselineAdjuster(48.0))),
                new ArrayList<>(),
                2.1,
                9865.6);
    }
}
